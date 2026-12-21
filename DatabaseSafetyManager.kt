package com.example.data.db

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.security.MessageDigest

/**
 * Verified pre-migration backup and safe non-destructive database recovery manager.
 * Guarantees that user learning data is never silently deleted during schema updates.
 */
object DatabaseSafetyManager {
    private const val BACKUP_DIR = "db_backups"
    private val SQLITE_MAGIC = "SQLite format 3\u0000".toByteArray(Charsets.US_ASCII)

    data class VerifiedBackupFile(
        val file: File,
        val fromVersion: Int,
        val toVersion: Int,
        val sizeBytes: Long,
        val sha256Hex: String,
        val integrityOk: Boolean
    )

    sealed class DatabaseHealthState {
        data object Healthy : DatabaseHealthState()
        data class MigratedWithBackup(
            val fromVersion: Int,
            val toVersion: Int,
            val backupFileName: String,
            val sha256Short: String
        ) : DatabaseHealthState()

        data class MigrationIssuePreserved(
            val message: String,
            val preservedFileName: String?
        ) : DatabaseHealthState()
    }

    @Volatile
    var lastHealthState: DatabaseHealthState = DatabaseHealthState.Healthy
        private set

    fun backupDirectory(context: Context): File {
        return File(context.applicationContext.filesDir, BACKUP_DIR).apply {
            if (!exists()) mkdirs()
        }
    }

    private val NO_DELETE_ERROR_HANDLER = android.database.DatabaseErrorHandler {
        // Intentionally do NOT delete the database file on corruption.
        // DatabaseSafetyManager preserves a forensic copy for recovery.
    }

    /**
     * Checks whether the first 16 bytes match the SQLite 3 file header magic without opening SQLite.
     */
    private fun hasSqliteHeaderMagic(file: File): Boolean {
        if (!file.exists() || file.length() < 100L) return false
        return try {
            val header = ByteArray(16)
            FileInputStream(file).use { input ->
                input.read(header) == 16 && header.contentEquals(SQLITE_MAGIC)
            }
        } catch (_: Throwable) {
            false
        }
    }

    /**
     * Reads SQLite header `user_version` safely without triggering migrations or modifying/deleting the file.
     * Returns 0 if the database file does not yet exist, -1 if unreadable/corrupt.
     */
    fun readOnDiskSchemaVersion(dbFile: File): Int {
        if (!dbFile.exists() || dbFile.length() < 100L) return 0
        if (!hasSqliteHeaderMagic(dbFile)) return -1
        return try {
            SQLiteDatabase.openDatabase(
                dbFile.absolutePath,
                null,
                SQLiteDatabase.OPEN_READONLY,
                NO_DELETE_ERROR_HANDLER
            ).use { db -> db.version }
        } catch (_: Throwable) {
            -1
        }
    }

    /**
     * Checks whether the database on disk is older than [targetVersion].
     * If so, copies it (including checkpointing WAL when possible) to `filesDir/db_backups/`,
     * verifies SQLite magic bytes, SHA-256 checksum, and `PRAGMA integrity_check`.
     */
    fun ensurePreMigrationBackup(
        context: Context,
        dbName: String,
        targetVersion: Int
    ): VerifiedBackupFile? {
        val dbFile = context.applicationContext.getDatabasePath(dbName)
        if (!dbFile.exists() || dbFile.length() < 100L) {
            return null
        }
        val diskVersion = readOnDiskSchemaVersion(dbFile)
        if (diskVersion <= 0 || diskVersion >= targetVersion) {
            if (diskVersion < 0) {
                val preserved = preserveCopy(context, dbFile, "unreadable")
                lastHealthState = DatabaseHealthState.MigrationIssuePreserved(
                    message = "Database header could not be read; original file preserved safely.",
                    preservedFileName = preserved?.name
                )
            }
            return null
        }

        // Attempt a passive WAL checkpoint so all recent writes reside inside the main .db file
        try {
            SQLiteDatabase.openDatabase(
                dbFile.absolutePath,
                null,
                SQLiteDatabase.OPEN_READWRITE,
                NO_DELETE_ERROR_HANDLER
            ).use { db ->
                db.rawQuery("PRAGMA wal_checkpoint(FULL)", null).use { c -> c.moveToFirst() }
            }
        } catch (_: Throwable) {
            // Best-effort checkpoint; still back up the primary file safely.
        }

        val timestamp = System.currentTimeMillis()
        val backupFile = File(
            backupDirectory(context),
            "dawoodzai_pre_v${diskVersion}_to_v${targetVersion}_${timestamp}.db.bak"
        )
        copyFile(dbFile, backupFile)

        val integrityOk = verifySqliteBackup(backupFile)
        val sha256 = computeSha256(backupFile)
        File(backupDirectory(context), "${backupFile.name}.sha256").writeText(sha256, Charsets.UTF_8)

        val verified = VerifiedBackupFile(
            file = backupFile,
            fromVersion = diskVersion,
            toVersion = targetVersion,
            sizeBytes = backupFile.length(),
            sha256Hex = sha256,
            integrityOk = integrityOk
        )
        lastHealthState = if (integrityOk) {
            DatabaseHealthState.MigratedWithBackup(
                fromVersion = diskVersion,
                toVersion = targetVersion,
                backupFileName = backupFile.name,
                sha256Short = sha256.take(12)
            )
        } else {
            DatabaseHealthState.MigrationIssuePreserved(
                message = "Pre-migration backup created, but integrity check flagged an issue. Original database was NOT deleted.",
                preservedFileName = backupFile.name
            )
        }
        return verified
    }

    /**
     * Preserves an unmigratable or damaged DB file inside `filesDir/db_backups/` without deleting history.
     */
    fun preserveCopy(context: Context, sourceDb: File, label: String): File? {
        if (!sourceDb.exists()) return null
        return try {
            val dest = File(
                backupDirectory(context),
                "preserved_${label}_${System.currentTimeMillis()}.db.bak"
            )
            copyFile(sourceDb, dest)
            dest
        } catch (_: Throwable) {
            null
        }
    }

    /**
     * Verifies a SQLite backup file has valid magic bytes and passes `PRAGMA integrity_check`.
     */
    fun verifySqliteBackup(file: File): Boolean {
        if (!file.exists() || file.length() < 100L) return false
        if (!hasSqliteHeaderMagic(file)) return false
        return try {
            SQLiteDatabase.openDatabase(
                file.absolutePath,
                null,
                SQLiteDatabase.OPEN_READONLY,
                NO_DELETE_ERROR_HANDLER
            ).use { db ->
                db.rawQuery("PRAGMA integrity_check", null).use { cursor ->
                    cursor.moveToFirst() && cursor.getString(0).equals("ok", ignoreCase = true)
                }
            }
        } catch (_: Throwable) {
            false
        }
    }

    fun listBackupFiles(context: Context): List<File> {
        return backupDirectory(context)
            .listFiles { f -> f.isFile && (f.name.endsWith(".db.bak") || f.name.endsWith(".json")) }
            ?.sortedByDescending { it.lastModified() }
            ?: emptyList()
    }

    fun computeSha256(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        FileInputStream(file).use { input ->
            val buf = ByteArray(8192)
            var read = input.read(buf)
            while (read > 0) {
                digest.update(buf, 0, read)
                read = input.read(buf)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    fun computeSha256(bytes: ByteArray): String {
        val digest = MessageDigest.getInstance("SHA-256")
        return digest.digest(bytes).joinToString("") { "%02x".format(it) }
    }

    fun reportMigrationFailure(context: Context, dbName: String, error: Throwable) {
        val dbFile = context.applicationContext.getDatabasePath(dbName)
        val preserved = preserveCopy(context, dbFile, "migration_failed")
        lastHealthState = DatabaseHealthState.MigrationIssuePreserved(
            message = error.message ?: "Schema migration failed; original database preserved.",
            preservedFileName = preserved?.name
        )
    }

    fun resetHealthStateForTesting() {
        lastHealthState = DatabaseHealthState.Healthy
    }

    private fun copyFile(src: File, dst: File) {
        FileInputStream(src).use { input ->
            FileOutputStream(dst).use { output ->
                input.copyTo(output)
                output.fd.sync()
            }
        }
    }
}

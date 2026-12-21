package com.example.ui.components

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.backup.BackupRestoreManager
import com.example.data.db.BackupHistoryEntity
import com.example.data.db.DatabaseSafetyManager
import com.example.data.prefs.AppLanguage
import com.example.ui.theme.MedAmber
import com.example.ui.theme.MedAmberSoft
import com.example.ui.theme.MedCrimson
import com.example.ui.theme.MedCrimsonSoft
import com.example.ui.theme.MedEmeraldDark
import kotlinx.coroutines.launch

@Composable
fun BackupAndSafetyCard(
    lang: AppLanguage,
    dbHealthState: DatabaseSafetyManager.DatabaseHealthState,
    backupHistory: List<BackupHistoryEntity>,
    statusMessage: Pair<String, String>?,
    hasLocalSnapshot: Boolean,
    onSaveSnapshot: () -> Unit,
    onExportToUri: (android.net.Uri) -> Unit,
    onReadUri: suspend (android.net.Uri) -> String?,
    onReadLocalSnapshot: () -> String?,
    onConfirmRestore: (String, BackupRestoreManager.RestoreMode) -> Unit,
    onDismissStatus: () -> Unit
) {
    val isPs = lang == AppLanguage.PS
    val scope = rememberCoroutineScope()

    var pendingRestoreJson by remember { mutableStateOf<String?>(null) }
    var pendingParsed by remember { mutableStateOf<BackupRestoreManager.ParsedBackup?>(null) }
    var validationError by remember { mutableStateOf<Pair<String, String>?>(null) }

    fun handleIncomingJson(raw: String?) {
        if (raw == null) {
            validationError = "Could not read selected backup file or it exceeded 10 MB." to
                "د بیک اپ فایل ونه لوستل شو یا تر ۱۰ MB لوی دی."
            return
        }
        when (val check = BackupRestoreManager.validateBackupJson(raw)) {
            is BackupRestoreManager.ValidationResult.Valid -> {
                pendingRestoreJson = raw
                pendingParsed = check.backup
            }
            is BackupRestoreManager.ValidationResult.Invalid -> {
                validationError = check.reasonEn to check.reasonPs
            }
        }
    }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) onExportToUri(uri)
    }

    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                val content = onReadUri(uri)
                handleIncomingJson(content)
            }
        }
    }

    if (pendingParsed != null && pendingRestoreJson != null) {
        val parsed = pendingParsed!!
        AlertDialog(
            onDismissRequest = { pendingParsed = null; pendingRestoreJson = null },
            title = {
                Text(if (isPs) "د بیک اپ تایید او بیا راګرځول" else "Validated Backup Ready")
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        if (isPs)
                            "د چکسم (SHA-256) تایید بریالی شو. تاسو کولی شئ اوسني معلومات یوځای (Merge) یا په بشپړه توګه بدل (Replace) کړئ. مخکې له بدلولو به یو خوندي بیک اپ جوړ شي."
                        else
                            "SHA-256 checksum verified. Choose Merge (keeps extra local items) or Replace. An automatic safety snapshot is saved before restoring.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        "• ${if (isPs) "نښه شوي" else "Bookmarks"}: ${parsed.bookmarks.size}\n" +
                            "• ${if (isPs) "پرمختګ" else "Progress"}: ${parsed.progress.size}\n" +
                            "• ${if (isPs) "ازموینې" else "Quizzes"}: ${parsed.quizAttempts.size}\n" +
                            "• ${if (isPs) "فلش کارډونه" else "Flashcards"}: ${parsed.flashcardMastery.size}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val json = pendingRestoreJson!!
                        pendingParsed = null; pendingRestoreJson = null
                        onConfirmRestore(json, BackupRestoreManager.RestoreMode.MERGE)
                    },
                    modifier = Modifier.testTag("confirm_restore_merge_button")
                ) {
                    Text(if (isPs) "یوځای کول (Merge)" else "Merge")
                }
            },
            dismissButton = {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    TextButton(
                        onClick = {
                            val json = pendingRestoreJson!!
                            pendingParsed = null; pendingRestoreJson = null
                            onConfirmRestore(json, BackupRestoreManager.RestoreMode.REPLACE)
                        },
                        modifier = Modifier.testTag("confirm_restore_replace_button")
                    ) {
                        Text(if (isPs) "بدلول" else "Replace", color = MedCrimson)
                    }
                    TextButton(onClick = { pendingParsed = null; pendingRestoreJson = null }) {
                        Text(if (isPs) "لغوه" else "Cancel")
                    }
                }
            }
        )
    }

    if (validationError != null) {
        val (errEn, errPs) = validationError!!
        AlertDialog(
            onDismissRequest = { validationError = null },
            title = { Text(if (isPs) "بیک اپ تایید نه شو" else "Backup Rejected Safely") },
            text = {
                Text(
                    if (isPs) "$errPs\nستاسو اوسني معلومات نه دي بدل شوي."
                    else "$errEn\nYour current data was NOT modified.",
                    style = MaterialTheme.typography.bodySmall
                )
            },
            confirmButton = {
                Button(onClick = { validationError = null }) {
                    Text(if (isPs) "سمه ده" else "OK")
                }
            }
        )
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth().testTag("backup_and_safety_card")
    ) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Filled.Shield, contentDescription = null, tint = MedEmeraldDark)
                Column {
                    Text(
                        if (isPs) "د معلوماتو خوندیتوب، بیک اپ او بیا راګرځول" else "Data Safety, Backup & Restore",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        if (isPs) "خوندي آفلاین JSON بیک اپ (د SHA-256 چکسم سره) • بې حذفه اپګریډ"
                        else "Offline JSON backup (SHA-256 verified) • Non-destructive migrations",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Database health state indicator
            when (dbHealthState) {
                is DatabaseSafetyManager.DatabaseHealthState.Healthy -> {
                    Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f), modifier = Modifier.fillMaxWidth()) {
                        Text(
                            if (isPs) "ډېټابیس روغ دی (نسخه v2 — خوندي migration فعاله ده)."
                            else "Database healthy (schema v2 — safe non-destructive migration enabled).",
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
                is DatabaseSafetyManager.DatabaseHealthState.MigratedWithBackup -> {
                    Surface(shape = RoundedCornerShape(10.dp), color = MedAmberSoft, modifier = Modifier.fillMaxWidth()) {
                        Text(
                            if (isPs)
                                "اپډېټ له v${dbHealthState.fromVersion} تر v${dbHealthState.toVersion} په خوندي توګه بشپړ شو. بیک اپ: ${dbHealthState.backupFileName}"
                            else
                                "Safely migrated v${dbHealthState.fromVersion} → v${dbHealthState.toVersion}. Verified backup: ${dbHealthState.backupFileName} (${dbHealthState.sha256Short})",
                            style = MaterialTheme.typography.labelSmall,
                            color = MedAmber,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
                is DatabaseSafetyManager.DatabaseHealthState.MigrationIssuePreserved -> {
                    Surface(shape = RoundedCornerShape(10.dp), color = MedCrimsonSoft, modifier = Modifier.fillMaxWidth()) {
                        Text(
                            if (isPs)
                                "د ډېټابیس ستونزه ثبت شوه، اصلي فایل خوندي پاتې دی: ${dbHealthState.preservedFileName ?: "—"}"
                            else
                                "Recovery notice: ${dbHealthState.message} Original preserved: ${dbHealthState.preservedFileName ?: "—"}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MedCrimson,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }

            if (statusMessage != null) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            if (isPs) statusMessage.second else statusMessage.first,
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(onClick = onDismissStatus) {
                            Text(if (isPs) "بندول" else "Dismiss")
                        }
                    }
                }
            }

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = {
                        exportLauncher.launch("dawoodzai_backup_${System.currentTimeMillis()}.json")
                    },
                    modifier = Modifier.weight(1f).height(48.dp).testTag("export_backup_button")
                ) {
                    Icon(Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.size(4.dp))
                    Text(if (isPs) "صادرول" else "Export")
                }
                OutlinedButton(
                    onClick = { importLauncher.launch(arrayOf("application/json", "text/plain", "*/*")) },
                    modifier = Modifier.weight(1f).height(48.dp).testTag("import_backup_button")
                ) {
                    Icon(Icons.Filled.UploadFile, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.size(4.dp))
                    Text(if (isPs) "واردول" else "Import")
                }
            }

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = onSaveSnapshot,
                    modifier = Modifier.weight(1f).height(48.dp).testTag("save_snapshot_button")
                ) {
                    Icon(Icons.Filled.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.size(4.dp))
                    Text(if (isPs) "محلي کاپي" else "Quick Copy")
                }
                OutlinedButton(
                    onClick = { handleIncomingJson(onReadLocalSnapshot()) },
                    enabled = hasLocalSnapshot,
                    modifier = Modifier.weight(1f).height(48.dp).testTag("restore_snapshot_button")
                ) {
                    Icon(Icons.Filled.Restore, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.size(4.dp))
                    Text(if (isPs) "بېرته راګرځول" else "Restore Copy")
                }
            }

            if (backupHistory.isNotEmpty()) {
                val latest = backupHistory.first()
                Text(
                    if (isPs) "وروستی عمل: ${latest.eventType} (${latest.itemCount} ریکارډونه • ${latest.checksumSha256})"
                    else "Last event: ${latest.eventType} • ${latest.summary}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

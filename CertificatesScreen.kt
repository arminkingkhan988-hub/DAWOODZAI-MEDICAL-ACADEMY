package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.backup.CertificatePdfExporter
import com.example.data.content.StudyPathsData
import com.example.data.db.CertificateEntity
import com.example.data.prefs.AppLanguage
import com.example.ui.components.AcademyTopBar
import com.example.ui.theme.MedAmber
import com.example.ui.theme.MedAmberSoft
import com.example.ui.theme.MedEmeraldDark
import com.example.ui.theme.MedNavy
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private data class CertCourseOption(val id: String, val en: String, val ps: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CertificatesScreen(
    lang: AppLanguage,
    defaultStudentName: String,
    completedCount: Int,
    quizCount: Int,
    certificates: List<CertificateEntity>,
    onBack: () -> Unit,
    onToggleLang: () -> Unit,
    onIssueCertificate: (courseId: String, titleEn: String, titlePs: String, studentName: String, achievement: String) -> Unit
) {
    val isPs = lang == AppLanguage.PS
    val context = LocalContext.current

    val courseOptions = remember {
        listOf(
            CertCourseOption("core_academy", "Medical & Nursing Foundations", "د طب او نرسنګ بنسټونه")
        ) + StudyPathsData.allPaths.map {
            CertCourseOption(it.id, it.title.en, it.title.ps)
        }
    }

    var nameInput by remember(defaultStudentName) {
        mutableStateOf(defaultStudentName.ifBlank { "" })
    }
    var selectedCourse by remember { mutableStateOf(courseOptions.first()) }
    var dropdownExpanded by remember { mutableStateOf(false) }
    var pendingPdfCert by remember { mutableStateOf<CertificateEntity?>(null) }

    val pdfLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        val cert = pendingPdfCert
        pendingPdfCert = null
        if (uri != null && cert != null) {
            try {
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    CertificatePdfExporter.writeCertificatePdf(cert, out)
                }
                Toast.makeText(
                    context,
                    if (isPs) "PDF سند خوندي شو!" else "Certificate PDF saved!",
                    Toast.LENGTH_SHORT
                ).show()
            } catch (e: Throwable) {
                Toast.makeText(
                    context,
                    if (isPs) "PDF خوندي نشو: ${e.message}" else "PDF export failed: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = if (isPs) "تعلیمي سندونه (PDF)" else "Certificates (PDF)",
                subtitle = if (isPs) "${certificates.size} خوندي شوي سندونه" else "${certificates.size} issued offline",
                lang = lang,
                onBack = onBack,
                onToggleLang = onToggleLang
            )
        }
    ) { pad ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(pad),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Mandatory prominent disclaimer
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MedAmberSoft,
                    border = BorderStroke(1.dp, MedAmber),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (isPs) CertificatePdfExporter.DISCLAIMER_PS else CertificatePdfExporter.DISCLAIMER_EN,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF78350F),
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }

            // Issue new certificate form
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            if (isPs) "نوی تعلیمي سند جوړ کړئ" else "Issue Educational Certificate",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        OutlinedTextField(
                            value = nameInput,
                            onValueChange = { nameInput = it.take(80) },
                            label = { Text(if (isPs) "د زده کوونکي نوم" else "Student Full Name") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("certificate_name_input")
                        )
                        ExposedDropdownMenuBox(
                            expanded = dropdownExpanded,
                            onExpandedChange = { dropdownExpanded = it }
                        ) {
                            OutlinedTextField(
                                value = if (isPs) selectedCourse.ps else selectedCourse.en,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text(if (isPs) "کورس / تعلیمي لار" else "Course / Study Path") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded) },
                                modifier = Modifier
                                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                    .fillMaxWidth()
                            )
                            ExposedDropdownMenu(
                                expanded = dropdownExpanded,
                                onDismissRequest = { dropdownExpanded = false }
                            ) {
                                courseOptions.forEach { opt ->
                                    DropdownMenuItem(
                                        text = { Text(if (isPs) opt.ps else opt.en) },
                                        onClick = {
                                            selectedCourse = opt
                                            dropdownExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                        Button(
                            onClick = {
                                val cleanName = nameInput.trim().ifBlank { "Dawoodzai Academy Learner" }
                                val achievement = "$completedCount lessons completed • $quizCount quizzes taken"
                                onIssueCertificate(selectedCourse.id, selectedCourse.en, selectedCourse.ps, cleanName, achievement)
                            },
                            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("issue_certificate_button")
                        ) {
                            Icon(Icons.Filled.WorkspacePremium, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.size(8.dp))
                            Text(if (isPs) "سند صادر او خوندي کړئ" else "Generate & Save Certificate")
                        }
                    }
                }
            }

            // Saved certificates list
            if (certificates.isEmpty()) {
                item {
                    Text(
                        text = if (isPs) "تراوسه کوم سند نه دی صادر شوی." else "No certificates issued yet. Generate one above and export it as PDF offline.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth().padding(20.dp)
                    )
                }
            } else {
                items(certificates, key = { it.certificateId }) { cert ->
                    val dateStr = remember(cert.issuedAt) {
                        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date(cert.issuedAt))
                    }
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MedNavy,
                        border = BorderStroke(1.5.dp, MedEmeraldDark),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Filled.WorkspacePremium, contentDescription = null, tint = MedEmeraldDark, modifier = Modifier.size(28.dp))
                                Text(cert.certificateId, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.72f))
                            }
                            Text(cert.studentName, style = MaterialTheme.typography.titleLarge, color = Color.White, fontWeight = FontWeight.Bold)
                            Text(if (isPs) cert.courseTitlePs else cert.courseTitleEn, style = MaterialTheme.typography.titleSmall, color = Color(0xFF6EE7B7), fontWeight = FontWeight.SemiBold)
                            Text("${cert.achievement} • $dateStr", style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.8f))
                            Spacer(Modifier.height(4.dp))
                            OutlinedButton(
                                onClick = {
                                    pendingPdfCert = cert
                                    pdfLauncher.launch("${cert.certificateId}.pdf")
                                },
                                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("export_pdf_${cert.certificateId}"),
                                border = BorderStroke(1.dp, Color(0xFF6EE7B7))
                            ) {
                                Icon(Icons.Filled.PictureAsPdf, contentDescription = null, tint = Color(0xFF6EE7B7), modifier = Modifier.size(18.dp))
                                Spacer(Modifier.size(8.dp))
                                Text(if (isPs) "د PDF په توګه صادرول" else "Export as PDF", color = Color.White)
                            }
                        }
                    }
                }
            }
        }
    }
}

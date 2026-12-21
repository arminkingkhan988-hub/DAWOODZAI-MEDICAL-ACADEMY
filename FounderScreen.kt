package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.FounderProfileData
import com.example.data.prefs.AppLanguage
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.SafetyBanner
import com.example.ui.theme.MedEmeraldDark
import com.example.ui.theme.MedNavy
import com.example.ui.theme.MedPrimaryBlue

/**
 * Dedicated About the Founder screen strictly displaying Toyebullah Arman's provided profile.
 * Zero invented credentials, licenses, degrees, awards, or external claims.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FounderScreen(
    lang: AppLanguage,
    onToggleLang: () -> Unit,
    onBack: () -> Unit
) {
    val isPs = lang == AppLanguage.PS

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = if (isPs) "د بنسټ ایښودونکي په اړه" else "About the Founder",
                subtitle = FounderProfileData.FOUNDER_NAME,
                lang = lang,
                onBack = onBack,
                onToggleLang = onToggleLang
            )
        }
    ) { pad ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .testTag("founder_screen_list"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Hero Profile Card
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    listOf(MedNavy, MedPrimaryBlue, Color(0xFF0F766E))
                                )
                            )
                            .padding(22.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(76.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.18f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Person,
                                    contentDescription = FounderProfileData.FOUNDER_NAME,
                                    tint = Color.White,
                                    modifier = Modifier.size(44.dp)
                                )
                            }
                            Text(
                                text = FounderProfileData.FOUNDER_NAME,
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isPs) "بنسټ ایښودونکی • ${FounderProfileData.PROJECT_NAME_PS}"
                                else "Founder • ${FounderProfileData.PROJECT_NAME_EN}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = Color.White.copy(alpha = 0.16f),
                                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
                            ) {
                                Text(
                                    text = if (isPs)
                                        "“${FounderProfileData.MOTTO_PS}”  •  ${FounderProfileData.MOTTO_EN}"
                                    else
                                        "“${FounderProfileData.MOTTO_EN}”  •  ${FounderProfileData.MOTTO_PS}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Color.White,
                                    fontStyle = FontStyle.Italic,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Mission
            item {
                FounderInfoCard(
                    icon = Icons.Filled.School,
                    accent = MedPrimaryBlue,
                    title = if (isPs) "رسالت (Mission)" else "Mission",
                    body = FounderProfileData.mission.get(isPs)
                )
            }

            // Personal Background & Vision
            item {
                FounderInfoCard(
                    icon = Icons.Filled.Lightbulb,
                    accent = Color(0xFF0F766E),
                    title = if (isPs) "شخصي شالید او لیدلوری" else "Personal Background & Vision",
                    body = FounderProfileData.background.get(isPs)
                )
            }

            // Long-Term Ambition
            item {
                FounderInfoCard(
                    icon = Icons.Filled.AutoAwesome,
                    accent = Color(0xFF6D28D9),
                    title = if (isPs) "اوږدمهاله هیله او خدمت" else "Long-Term Ambition",
                    body = FounderProfileData.ambition.get(isPs)
                )
            }

            // Family Values
            item {
                FounderInfoCard(
                    icon = Icons.Filled.Favorite,
                    accent = Color(0xFFBE123C),
                    title = if (isPs) "د کورنۍ ارزښتونه (مور او پلار)" else "Family Values",
                    body = FounderProfileData.familyValues.get(isPs)
                )
            }

            // 9 Personal Values
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Filled.Verified, contentDescription = null, tint = MedEmeraldDark)
                            Text(
                                text = if (isPs) "بنسټیز شخصي ارزښتونه (۹ ارزښتونه)" else "Personal Values (9 Core Principles)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FounderProfileData.personalValues.forEachIndexed { idx, value ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                                ) {
                                    Text(
                                        text = "${idx + 1}. ${value.get(isPs)}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Project Purpose & Transparency Notice
            item {
                FounderInfoCard(
                    icon = Icons.Filled.HealthAndSafety,
                    accent = MedEmeraldDark,
                    title = if (isPs) "د پروژې موخه او روڼتیا" else "Project Purpose & Honesty Notice",
                    body = FounderProfileData.projectPurpose.get(isPs)
                )
            }

            item {
                SafetyBanner(
                    text = if (isPs)
                        "یادونه: په دې پاڼه کې هېڅ جعلي سند، جایزه یا غير تایید شوی لقب نه دی لیکل شوی. ټول معلومات د بنسټ ایښودونکي د ورکړل شوي پروفایل له مخې دي."
                    else
                        "Transparency Notice: This profile presents only the verified information provided by the founder. No unverified credentials, degrees, licenses, or awards are listed."
                )
            }
        }
    }
}

@Composable
private fun FounderInfoCard(
    icon: ImageVector,
    accent: Color,
    title: String,
    body: String
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(accent.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(20.dp))
                }
                Spacer(Modifier.width(10.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

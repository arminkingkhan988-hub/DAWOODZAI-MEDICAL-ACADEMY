package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.EcgAcademyData
import com.example.data.model.EcgAcademyRhythmId
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Interactive educational ECG strip renderer on standard pink 1mm/5mm graph paper.
 * Supports all 16 ECG Academy rhythms, calibration pulse, P/QRS/T wave annotations,
 * pause/resume animation, and optional caliper measurement lines.
 */
@Composable
fun EcgAcademyCanvas(
    rhythmId: EcgAcademyRhythmId,
    heartRateBpm: Int,
    isPlaying: Boolean,
    showWaveLabels: Boolean,
    showCalibrationPulse: Boolean,
    showCaliper: Boolean,
    caliperStartBox: Float,
    caliperEndBox: Float,
    modifier: Modifier = Modifier
) {
    var scrollSeconds by remember(rhythmId) { mutableFloatStateOf(0f) }

    LaunchedEffect(isPlaying, rhythmId) {
        if (!isPlaying) return@LaunchedEffect
        var lastNs = 0L
        while (true) {
            withFrameNanos { ns ->
                if (lastNs != 0L) {
                    val dt = ((ns - lastNs) / 1_000_000_000f).coerceAtMost(0.05f)
                    scrollSeconds += dt
                }
                lastNs = ns
            }
        }
    }

    val totalBoxesVisible = 25f // 5 seconds across strip (5 large boxes/sec)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(210.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0xFFFFF5F6))
            .border(1.5.dp, Color(0xFFE5A8B1), RoundedCornerShape(14.dp))
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val w = size.width
            val h = size.height
            val pxPerSmallBox = w / (totalBoxesVisible * 5f)
            val pxPerLargeBox = pxPerSmallBox * 5f
            val baselineY = h * 0.60f

            // 1 mm pink grid
            val minorColor = Color(0xFFF6D2D7)
            val majorColor = Color(0xFFE69FA9)
            var x = 0f
            var col = 0
            while (x <= w) {
                drawLine(
                    color = if (col % 5 == 0) majorColor else minorColor,
                    start = Offset(x, 0f),
                    end = Offset(x, h),
                    strokeWidth = if (col % 5 == 0) 1.5f else 0.75f
                )
                x += pxPerSmallBox
                col++
            }
            var y = 0f
            var row = 0
            while (y <= h) {
                drawLine(
                    color = if (row % 5 == 0) majorColor else minorColor,
                    start = Offset(0f, y),
                    end = Offset(w, y),
                    strokeWidth = if (row % 5 == 0) 1.5f else 0.75f
                )
                y += pxPerSmallBox
                row++
            }

            // Standard 1 mV (10 small boxes) calibration pulse on left edge
            val traceStartX = if (showCalibrationPulse) pxPerSmallBox * 9f else 0f
            if (showCalibrationPulse) {
                val calPath = Path().apply {
                    val calTop = baselineY - pxPerSmallBox * 10f
                    moveTo(0f, baselineY)
                    lineTo(pxPerSmallBox * 1.5f, baselineY)
                    lineTo(pxPerSmallBox * 1.5f, calTop)
                    lineTo(pxPerSmallBox * 6.5f, calTop)
                    lineTo(pxPerSmallBox * 6.5f, baselineY)
                    lineTo(traceStartX, baselineY)
                }
                drawPath(calPath, Color(0xFF14212B), style = Stroke(3f, cap = StrokeCap.Round, join = StrokeJoin.Round))
            }

            // Synthesize waveform samples across strip (5 seconds total width)
            val path = Path()
            val sampleStepPx = 2f
            val gainPx = pxPerSmallBox * 10f // 1 mV = 10 small boxes
            var first = true
            var sx = traceStartX
            val totalWidthSeconds = totalBoxesVisible * 0.2f
            while (sx <= w) {
                val tSec = scrollSeconds + ((sx - traceStartX) / w) * totalWidthSeconds
                val mv = sampleEcgMv(rhythmId, tSec, heartRateBpm)
                val sy = (baselineY - mv * gainPx).coerceIn(10f, h - 10f)
                if (first) {
                    path.moveTo(sx, sy)
                    first = false
                } else {
                    path.lineTo(sx, sy)
                }
                sx += sampleStepPx
            }
            drawPath(
                path = path,
                color = Color(0xFF0E1B24),
                style = Stroke(width = 3.2f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )

            // Optional wave label markers (educational orientation on regular beats)
            if (showWaveLabels && rhythmId != EcgAcademyRhythmId.VENTRICULAR_FIBRILLATION) {
                val period = 60f / heartRateBpm.coerceIn(25, 220)
                val labelPaint = android.graphics.Paint().apply {
                    color = android.graphics.Color.rgb(0, 96, 100)
                    textSize = 26f
                    isFakeBoldText = true
                    isAntiAlias = true
                }
                val beatStartSec = ((scrollSeconds / period).toInt() + 1) * period
                val beatLocalX = traceStartX + ((beatStartSec - scrollSeconds) / totalWidthSeconds) * w
                val pxPerSec = w / totalWidthSeconds
                if (beatLocalX in traceStartX..(w - pxPerSec * 0.5f)) {
                    if (rhythmId != EcgAcademyRhythmId.ATRIAL_FIBRILLATION &&
                        rhythmId != EcgAcademyRhythmId.VENTRICULAR_TACHYCARDIA &&
                        rhythmId != EcgAcademyRhythmId.ATRIAL_FLUTTER
                    ) {
                        drawContext.canvas.nativeCanvas.drawText("P", beatLocalX + pxPerSec * 0.14f, baselineY - gainPx * 0.34f, labelPaint)
                    }
                    drawContext.canvas.nativeCanvas.drawText("QRS", beatLocalX + pxPerSec * 0.30f, baselineY - gainPx * 0.92f, labelPaint)
                    drawContext.canvas.nativeCanvas.drawText("T", beatLocalX + pxPerSec * 0.54f, baselineY - gainPx * 0.44f, labelPaint)
                }
            }

            // Interactive caliper measurement overlay
            if (showCaliper) {
                val x1 = caliperStartBox * pxPerSmallBox
                val x2 = caliperEndBox * pxPerSmallBox
                val calColor = Color(0xFF1565C0)
                drawLine(calColor, Offset(x1, 14f), Offset(x1, h - 14f), strokeWidth = 3f)
                drawLine(calColor, Offset(x2, 14f), Offset(x2, h - 14f), strokeWidth = 3f)
                drawLine(calColor, Offset(x1, 32f), Offset(x2, 32f), strokeWidth = 3f)
                // Draw subtle translucent span
                drawRect(
                    color = calColor.copy(alpha = 0.10f),
                    topLeft = Offset(minOf(x1, x2), 0f),
                    size = androidx.compose.ui.geometry.Size(kotlin.math.abs(x2 - x1), h)
                )
            }

            // Bottom corner speed/gain legend
            val legendPaint = android.graphics.Paint().apply {
                color = android.graphics.Color.rgb(120, 48, 60)
                textSize = 21f
                isAntiAlias = true
            }
            drawContext.canvas.nativeCanvas.drawText(
                "25 mm/s · 10 mm/mV · 1 large box = 0.20 s",
                16f,
                h - 14f,
                legendPaint
            )
            // Keep unused warning quiet
            val _ignore = pxPerLargeBox
        }
    }
}

@Composable
fun EcgPermanentDisclaimerBanner(
    isPashto: Boolean,
    modifier: Modifier = Modifier
) {
    Surface(
        color = Color(0xFFFFF3E0),
        shape = RoundedCornerShape(12.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE65100)),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                Icons.Default.Warning,
                contentDescription = null,
                tint = Color(0xFFE65100),
                modifier = Modifier.size(18.dp).padding(top = 1.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = if (isPashto) EcgAcademyData.DISCLAIMER_PS else EcgAcademyData.DISCLAIMER_EN,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF4E2600)
            )
        }
    }
}

private fun gaussian(x: Float, mu: Float, sigma: Float, amp: Float): Float {
    val d = (x - mu) / sigma
    return amp * exp((-0.5f * d * d).toDouble()).toFloat()
}

private fun normalBeatMv(phase: Float, prShift: Float = 0f, wideQrs: Boolean = false, stShift: Float = 0f, showP: Boolean = true): Float {
    val p = if (showP) gaussian(phase, 0.16f, 0.032f, 0.14f) else 0f
    val qrsCenter = 0.34f + prShift
    val wScale = if (wideQrs) 2.1f else 1.0f
    val q = gaussian(phase, qrsCenter - 0.025f * wScale, 0.011f * wScale, -0.14f)
    val r = gaussian(phase, qrsCenter, 0.014f * wScale, 0.92f)
    val r2 = if (wideQrs) gaussian(phase, qrsCenter + 0.032f, 0.016f, 0.48f) else 0f
    val s = gaussian(phase, qrsCenter + 0.028f * wScale, 0.013f * wScale, -0.24f)
    val st = if (stShift != 0f) gaussian(phase, qrsCenter + 0.10f, 0.07f, stShift) else 0f
    val t = gaussian(phase, qrsCenter + 0.22f, 0.048f, if (stShift > 0f) 0.32f else 0.24f)
    return p + q + r + r2 + s + st + t
}

/**
 * Pure mathematical waveform synthesizer (millivolts) for all 16 ECG Academy rhythms.
 */
fun sampleEcgMv(rhythmId: EcgAcademyRhythmId, tSec: Float, hrBpm: Int): Float {
    val safeHr = hrBpm.coerceIn(25, 220)
    val period = 60f / safeHr
    return when (rhythmId) {
        EcgAcademyRhythmId.NORMAL_SINUS,
        EcgAcademyRhythmId.SINUS_BRADYCARDIA,
        EcgAcademyRhythmId.SINUS_TACHYCARDIA -> {
            val ph = ((tSec % period) + period) % period / period
            normalBeatMv(ph)
        }
        EcgAcademyRhythmId.ATRIAL_FIBRILLATION -> {
            // Chaotic fibrillatory baseline + irregular R-R sequence
            val fib = 0.055f * sin(tSec * 29.0).toFloat() + 0.04f * sin(tSec * 43.0 + 1.3).toFloat()
            val rrCycle = 3.2f
            val localT = ((tSec % rrCycle) + rrCycle) % rrCycle
            val beatOffsets = listOf(0.18f, 0.62f, 1.24f, 1.66f, 2.52f)
            val qrs = beatOffsets.sumOf { off ->
                val d = localT - off
                if (d in -0.25f..0.45f) {
                    normalBeatMv(d / 0.7f + 0.1f, showP = false).toDouble()
                } else 0.0
            }.toFloat()
            fib + qrs
        }
        EcgAcademyRhythmId.ATRIAL_FLUTTER -> {
            // Classic ~300/min sawtooth baseline (period 0.2s) + regular ventricular beats
            val fPeriod = 0.20f
            val fPh = ((tSec % fPeriod) + fPeriod) % fPeriod / fPeriod
            val sawtooth = -0.18f * fPh + 0.09f
            val ph = ((tSec % period) + period) % period / period
            sawtooth + normalBeatMv(ph, showP = false)
        }
        EcgAcademyRhythmId.SVT -> {
            val ph = ((tSec % period) + period) % period / period
            gaussian(ph, 0.34f, 0.022f, -0.12f) +
                gaussian(ph, 0.37f, 0.026f, 0.90f) +
                gaussian(ph, 0.40f, 0.022f, -0.22f) +
                gaussian(ph, 0.62f, 0.08f, 0.22f)
        }
        EcgAcademyRhythmId.PVC -> {
            val beatIndex = (tSec / period).toInt()
            val ph = ((tSec % period) + period) % period / period
            if (beatIndex % 4 == 3) {
                // Early wide bizarre PVC with discordant T
                gaussian(ph, 0.22f, 0.055f, 0.88f) +
                    gaussian(ph, 0.33f, 0.045f, -0.58f) +
                    gaussian(ph, 0.56f, 0.085f, -0.28f)
            } else {
                normalBeatMv(ph)
            }
        }
        EcgAcademyRhythmId.VENTRICULAR_TACHYCARDIA -> {
            val ph = ((tSec % period) + period) % period / period
            (0.75f * sin(ph * 2f * PI.toFloat()) + 0.24f * sin(ph * 4f * PI.toFloat())).toFloat()
        }
        EcgAcademyRhythmId.VENTRICULAR_FIBRILLATION -> {
            (0.28f * sin(tSec * 23.0) + 0.22f * sin(tSec * 37.0 + 0.8) + 0.16f * sin(tSec * 53.0 + 2.1)).toFloat()
        }
        EcgAcademyRhythmId.FIRST_DEGREE_AV_BLOCK -> {
            val ph = ((tSec % period) + period) % period / period
            normalBeatMv(ph, prShift = 0.12f)
        }
        EcgAcademyRhythmId.SECOND_DEGREE_MOBITZ_I -> {
            val beatIdx = (tSec / period).toInt() % 4
            val ph = ((tSec % period) + period) % period / period
            when (beatIdx) {
                0 -> normalBeatMv(ph, prShift = 0.00f)
                1 -> normalBeatMv(ph, prShift = 0.08f)
                2 -> normalBeatMv(ph, prShift = 0.15f)
                else -> gaussian(ph, 0.16f, 0.032f, 0.15f) // Dropped QRS!
            }
        }
        EcgAcademyRhythmId.SECOND_DEGREE_MOBITZ_II -> {
            val beatIdx = (tSec / period).toInt() % 3
            val ph = ((tSec % period) + period) % period / period
            if (beatIdx == 2) gaussian(ph, 0.16f, 0.032f, 0.15f) // Suddenly dropped QRS with fixed PR
            else normalBeatMv(ph, wideQrs = true)
        }
        EcgAcademyRhythmId.THIRD_DEGREE_AV_BLOCK -> {
            // Independent P waves (75/min) + slow wide escape QRS
            val pPeriod = 0.80f
            val pPh = ((tSec % pPeriod) + pPeriod) % pPeriod / pPeriod
            val vPeriod = 60f / safeHr.coerceIn(25, 45)
            val vPh = ((tSec % vPeriod) + vPeriod) % vPeriod / vPeriod
            gaussian(pPh, 0.25f, 0.032f, 0.15f) + normalBeatMv(vPh, wideQrs = true, showP = false)
        }
        EcgAcademyRhythmId.BUNDLE_BRANCH_BLOCK -> {
            val ph = ((tSec % period) + period) % period / period
            normalBeatMv(ph, wideQrs = true)
        }
        EcgAcademyRhythmId.ST_ELEVATION_PATTERN -> {
            val ph = ((tSec % period) + period) % period / period
            normalBeatMv(ph, stShift = 0.34f)
        }
        EcgAcademyRhythmId.ST_DEPRESSION_PATTERN -> {
            val ph = ((tSec % period) + period) % period / period
            normalBeatMv(ph, stShift = -0.26f)
        }
    }
}

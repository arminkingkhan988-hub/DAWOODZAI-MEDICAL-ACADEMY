package com.example.data.backup

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import com.example.data.db.CertificateEntity
import java.io.OutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

/**
 * Pure Android PDF Certificate Generator (uses built-in android.graphics.pdf.PdfDocument —
 * ZERO extra libraries or permissions required).
 *
 * SAFETY & HONESTY NOTICE:
 * Generated PDFs explicitly declare they are EDUCATIONAL COMPLETION RECORDS ONLY —
 * NOT professional nursing licenses, university degrees, or official clinical qualifications.
 */
object CertificatePdfExporter {

    const val DISCLAIMER_EN =
        "EDUCATIONAL RECORD ONLY — This certificate confirms offline self-study completion inside Dawoodzai Medical Academy. It is NOT a professional nursing license, university degree, board certification, or clinical qualification."
    const val DISCLAIMER_PS =
        "یوازې تعلیمي سند — دا سند مسلکي نرسنګ جواز، پوهنتوني ډګري یا رسمي کلینیکي تصدیق نه دی."

    fun generateCertificateId(courseId: String): String {
        val prefix = courseId.uppercase(Locale.US).replace(Regex("[^A-Z0-9]"), "").take(4).ifEmpty { "DMA" }
        val suffix = UUID.randomUUID().toString().replace("-", "").take(8).uppercase(Locale.US)
        return "DMA-$prefix-$suffix"
    }

    fun writeCertificatePdf(certificate: CertificateEntity, outputStream: OutputStream) {
        val document = PdfDocument()
        // A4 Landscape in PostScript points (72 dpi): 842 x 595
        val pageInfo = PdfDocument.PageInfo.Builder(842, 595, 1).create()
        val page = document.startPage(pageInfo)
        drawCertificateCanvas(page.canvas, certificate, 842f, 595f)
        document.finishPage(page)
        document.writeTo(outputStream)
        outputStream.flush()
        document.close()
    }

    internal fun drawCertificateCanvas(canvas: Canvas, cert: CertificateEntity, w: Float, h: Float) {
        // Background
        canvas.drawColor(Color.parseColor("#F8FAFC"))

        // Outer & inner navy/emerald border
        val outerBorder = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 10f
            color = Color.parseColor("#0F172A")
        }
        canvas.drawRect(RectF(24f, 24f, w - 24f, h - 24f), outerBorder)

        val innerBorder = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 3f
            color = Color.parseColor("#047857")
        }
        canvas.drawRect(RectF(38f, 38f, w - 38f, h - 38f), innerBorder)

        // Header accent band
        val bandPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = Color.parseColor("#0F172A")
        }
        canvas.drawRect(RectF(42f, 42f, w - 42f, 134f), bandPaint)

        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textAlign = Paint.Align.CENTER
            textSize = 28f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        canvas.drawText("DAWOODZAI MEDICAL ACADEMY", w / 2f, 88f, titlePaint)

        val subHeaderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#6EE7B7")
            textAlign = Paint.Align.CENTER
            textSize = 15f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        canvas.drawText("داودزی طبي اکاډمي  •  CERTIFICATE OF EDUCATIONAL COMPLETION", w / 2f, 116f, subHeaderPaint)

        // Body
        val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#475569")
            textAlign = Paint.Align.CENTER
            textSize = 14f
        }
        canvas.drawText("This certifies that", w / 2f, 186f, labelPaint)

        val namePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#0F172A")
            textAlign = Paint.Align.CENTER
            textSize = 32f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        canvas.drawText(cert.studentName.ifBlank { "Dawoodzai Academy Learner" }, w / 2f, 234f, namePaint)

        val rulePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#047857")
            strokeWidth = 2f
        }
        canvas.drawLine(w * 0.24f, 248f, w * 0.76f, 248f, rulePaint)

        canvas.drawText("has successfully completed the offline self-study track:", w / 2f, 286f, labelPaint)

        val coursePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1D4ED8")
            textAlign = Paint.Align.CENTER
            textSize = 23f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        canvas.drawText(cert.courseTitleEn, w / 2f, 324f, coursePaint)

        val achievePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#047857")
            textAlign = Paint.Align.CENTER
            textSize = 15f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        canvas.drawText("Achievement: ${cert.achievement}", w / 2f, 360f, achievePaint)

        val dateStr = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date(cert.issuedAt))
        val metaPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#334155")
            textSize = 13f
            textAlign = Paint.Align.LEFT
        }
        canvas.drawText("Issue Date: $dateStr", 80f, 434f, metaPaint)

        metaPaint.textAlign = Paint.Align.RIGHT
        canvas.drawText("Certificate ID: ${cert.certificateId}", w - 80f, 434f, metaPaint)

        // Prominent Educational Disclaimer Box
        val discBg = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#FEF3C7")
        }
        canvas.drawRoundRect(RectF(70f, 466f, w - 70f, 540f), 10f, 10f, discBg)

        val discStroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 1.5f
            color = Color.parseColor("#D97706")
        }
        canvas.drawRoundRect(RectF(70f, 466f, w - 70f, 540f), 10f, 10f, discStroke)

        val discTitle = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#92400E")
            textAlign = Paint.Align.CENTER
            textSize = 11.5f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        canvas.drawText("EDUCATIONAL COMPLETION CERTIFICATE ONLY — NOT A LICENSE, DEGREE, OR CLINICAL QUALIFICATION", w / 2f, 492f, discTitle)

        val discBody = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#78350F")
            textAlign = Paint.Align.CENTER
            textSize = 10.5f
        }
        canvas.drawText("Issued locally inside Dawoodzai Medical Academy for personal educational tracking. Always follow licensed medical institutions.", w / 2f, 514f, discBody)
        canvas.drawText(DISCLAIMER_PS, w / 2f, 530f, discBody)
    }
}

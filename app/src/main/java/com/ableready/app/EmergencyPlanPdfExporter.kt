package com.ableready.app

import android.content.ContentValues
import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream

object EmergencyPlanPdfExporter {

    fun exportToPdf(context: Context, planText: String): Boolean {
        val document = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = document.startPage(pageInfo)

        val paint = Paint().apply {
            textSize = 12f
            isAntiAlias = true
        }

        var y = 48f
        val x = 36f
        val lineHeight = 18f

        planText.lines().forEach { line ->
            if (y > 800f) return@forEach
            page.canvas.drawText(line, x, y, paint)
            y += lineHeight
        }

        document.finishPage(page)

        val fileName = "AbleReady_Emergency_Plan.pdf"
        return try {
            val out: OutputStream? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val values = ContentValues().apply {
                    put(MediaStore.Downloads.DISPLAY_NAME, fileName)
                    put(MediaStore.Downloads.MIME_TYPE, "application/pdf")
                    put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
                }
                val uri = context.contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
                uri?.let { context.contentResolver.openOutputStream(it) }
            } else {
                val dir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS)
                FileOutputStream(File(dir, fileName))
            }

            out?.use { document.writeTo(it) }
            out != null
        } catch (_: Exception) {
            false
        } finally {
            document.close()
        }
    }
}

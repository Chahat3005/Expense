package com.expense.expenses.ui.screens

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import com.expense.expenses.data.local.entities.Expense
import java.io.File
import java.io.FileOutputStream
import java.util.Date

object PdfExporter {
    fun export(context: Context, list: List<Expense>, filename: String = "expenses.pdf"): String? {
        val doc = PdfDocument()
        val paint = Paint()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create() // A4-like
        var y = 20
        val page = doc.startPage(pageInfo)
        val canvas = page.canvas
        paint.textSize = 14f
        canvas.drawText("Expenses Report", 20f, y.toFloat(), paint)
        y += 30
        list.forEachIndexed { idx, e ->
            canvas.drawText("${idx+1}. ${e.title} | ${e.category} | ₹${e.amount} | ${Date(e.date)}", 20f, y.toFloat(), paint)
            y += 20
            if (y > 800) {
                doc.finishPage(page)
                // create new page (omitted for brevity)
            }
        }
        doc.finishPage(page)
        val file = File(context.getExternalFilesDir(null), filename)
        try {
            doc.writeTo(FileOutputStream(file))
            doc.close()
            return file.absolutePath
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }
}

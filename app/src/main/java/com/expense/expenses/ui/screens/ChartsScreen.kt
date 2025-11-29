package com.expense.expenses.ui.screens

import android.view.ViewGroup
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.expense.expenses.data.local.entities.Expense
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.utils.ColorTemplate

@Composable
fun ChartsScreen(expenses: List<Expense>) {
    val categories = expenses.groupBy { it.category }
        .mapValues { entry -> entry.value.sumOf { expense -> expense.amount } }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Spending by Category", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))

        AndroidView(
            factory = { context ->
                PieChart(context).apply {
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        800
                    )
                    description.isEnabled = false
                    isRotationEnabled = true
                    legend.isEnabled = true
                    setUsePercentValues(true)
                    setEntryLabelColor(android.graphics.Color.BLACK)
                    setEntryLabelTextSize(12f)
                }
            },
            update = { chart ->
                if (categories.isNotEmpty()) {
                    val entries = categories.map { PieEntry(it.value.toFloat(), it.key) }

                    val dataSet = PieDataSet(entries, "")
                    dataSet.sliceSpace = 3f
                    dataSet.valueTextSize = 14f
                    dataSet.valueTextColor = android.graphics.Color.WHITE

                    dataSet.colors = ColorTemplate.MATERIAL_COLORS.toList() + ColorTemplate.VORDIPLOM_COLORS.toList()

                    val pieData = PieData(dataSet)
                    chart.data = pieData
                } else {
                    chart.clear()
                }
                chart.invalidate()
            }
        )
        Spacer(Modifier.height(20.dp))
    }
}

package com.expense.expenses.ui.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Icon
import com.expense.expenses.data.local.entities.Expense
import com.expense.expenses.viewmodel.ExpenseViewModel

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.style.TextAlign
import com.expense.expenses.ui.theme.White
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.ZoneId
import java.time.temporal.TemporalAdjusters

@Composable
fun FilterBar(onFilterSelected: (from: Long, to: Long, category: String?) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
        DropdownMenuWithOptions(listOf("All", "Today", "This Week", "This Month", "Custom")) { opt ->
            when (opt) {
                "All" -> onFilterSelected(0L, Long.MAX_VALUE, null)
                "Today" -> {
                    val todayStart =
                        LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
                    onFilterSelected(todayStart, System.currentTimeMillis(), null)
                }
                "This Week" -> {
                    val weekStart = LocalDate.now()
                        .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
                        .atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
                    onFilterSelected(weekStart, System.currentTimeMillis(), null)
                }
                "This Month" -> {
                    val first = LocalDate.now().withDayOfMonth(1).atStartOfDay(ZoneId.systemDefault())
                        .toInstant().toEpochMilli()
                    onFilterSelected(first, System.currentTimeMillis(), null)
                }
                "Custom" -> {
                }
                else -> onFilterSelected(0L, Long.MAX_VALUE, null)
            }
        }

        DropdownMenuWithOptions(
            listOf(
                "All Categories",
                "Food",
                "Transport",
                "Entertainment",
                "Bills"
            )
        ) { cat ->
            val category = if (cat == "All Categories") null else cat
            onFilterSelected(0L, Long.MAX_VALUE, category)
        }
    }
}


@Composable
fun DropdownMenuWithOptions(
    options: List<String>,
    onOptionSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedOptionText by remember { mutableStateOf(options.firstOrNull() ?: "") }

    Box(
        modifier = Modifier
            .width(IntrinsicSize.Min)
            .padding(8.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(
                White
            )
            .clickable { expanded = true },
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = selectedOptionText,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,

            )
            Icon(
                imageVector = Icons.Default.ArrowDropDown,
                contentDescription = "Open dropdown"
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { selectionOption ->
                DropdownMenuItem(
                    text = { Text(selectionOption) },
                    onClick = {
                        selectedOptionText = selectionOption
                        onOptionSelected(selectionOption)
                        expanded = false
                    }
                )
            }
        }
    }
}

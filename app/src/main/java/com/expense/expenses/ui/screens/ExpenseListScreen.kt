package com.expense.expenses.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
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
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import com.expense.expenses.R
import com.expense.expenses.ui.theme.Pink40
import com.expense.expenses.ui.theme.White

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseListScreen(
    viewModel: ExpenseViewModel,
    onAddClick: () -> Unit,
    onChartsClick: () -> Unit,
    onExportClick: () -> Unit,
) {
    val state = viewModel.state.collectAsState().value

    Scaffold(
        topBar = {
            TopAppBar(
                title = {Text("Expense Tracker") },
                actions = {
                    IconButton(onClick = onChartsClick) {
                        Image(
                            painter = painterResource(R.drawable.bar_chart),
                            contentDescription = null,
                            modifier = Modifier.size(26.dp)
                                .clickable(onClick = onChartsClick)
                        )
                    }
//                    IconButton(onClick = onExportClick) {
//                        Image(
//                            painter = painterResource(R.drawable.export), contentDescription = null,
//                            modifier = Modifier.size(26.dp)
//                                .clickable(onClick = onExportClick)
//                        )
//
//                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick,
                containerColor = White
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add Expense")
            }
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Pink40,
                            White
                        )
                    )
                )
        ) {
//            FilterBar { from, to, category ->
//                // This is where you handle the filter selection.
//                // You will need to update your ViewModel to handle these new states.
//                // For now, let's just print the values to see it working.
//                println("Filter selected: from=$from, to=$to, category=$category")
//
//                // TODO: Update your ViewModel to accept a new Flow of filtered expenses
//                // and collect it here instead of the default `state.expenses`.
//                // Example:
//                if (category != null) {
//                    viewModel.getExpensesByCategory(category)
//                } else {
//                    viewModel.getExpensesBetween(from, to)
//                }
//            }

            Text(
                "Total Expense: ₹${state.total}",
                color = White,
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.headlineSmall
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(state.expenses) { expense ->
                    ExpenseItem(expense) {
                        viewModel.deleteExpense(expense)
                    }
                }
            }
        }
    }
}

@Composable
fun ExpenseItem(expense: Expense, onDelete: () -> Unit) {
    Card(modifier =
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp),
        elevation = CardDefaults.cardElevation(5.dp)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(expense.title, style = MaterialTheme.typography.titleMedium)
                Text(expense.category, style = MaterialTheme.typography.bodySmall)
                Text("₹${expense.amount}", style = MaterialTheme.typography.bodyLarge)
            }
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = "Delete",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

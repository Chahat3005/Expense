package com.expense.expenses.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.expense.expenses.ui.theme.Black
import com.expense.expenses.ui.theme.Pink40
import com.expense.expenses.ui.theme.White
import com.expense.expenses.viewmodel.ExpenseViewModel


@Composable
fun SettingsScreen(vm: ExpenseViewModel) {
    var budgetInput by remember { mutableStateOf(vm.budgetLimit.toString()) }

    Column(Modifier.padding(16.dp)) {
        Button(onClick = { /* TODO: sign in anonymously or show auth UI */ }) {
            Text("Connect to Cloud (Firebase)")
        }
        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = budgetInput,
                onValueChange = { newValue ->
                    if (newValue.isEmpty() || newValue.matches(Regex("^\\d*\\.?\\d*\$"))) {
                        budgetInput = newValue
                    }
                },
                label = { Text("Monthly Budget") },
                modifier = Modifier.fillMaxWidth()
                    .padding(10.dp)
                    .clip(RoundedCornerShape(14.dp)),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Black,
                    unfocusedBorderColor = Black,
                    cursorColor = Black,
                    focusedContainerColor = White,
                    unfocusedContainerColor = White
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )
            Spacer(Modifier.padding(horizontal = 8.dp))
            Button(
                onClick = {
                    val newLimit = budgetInput.toDoubleOrNull() ?: 0.0
                    vm.updateBudgetLimit(newLimit)
                },
                modifier = Modifier.fillMaxWidth()
                    .padding(30.dp)
                    .clip(RoundedCornerShape(14.dp)),
                shape = RoundedCornerShape(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Pink40,
                                    White
                                )
                            )
                        )
                ) {
                    Text(
                        "Set",
                        color = White,
                        modifier = Modifier.align(Alignment.Center),
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}


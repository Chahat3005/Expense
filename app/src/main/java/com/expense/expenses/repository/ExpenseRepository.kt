package com.expense.expenses.repository

import com.expense.expenses.data.local.entities.Expense
import kotlinx.coroutines.flow.Flow

interface ExpenseRepository {
    fun getExpenses(): Flow<List<Expense>>
    suspend fun addExpense(expense: Expense)
    suspend fun deleteExpense(expense: Expense)
    fun getExpensesBetween(from: Long, to: Long): Flow<List<Expense>>
    fun getExpensesByCategory(category: String): Flow<List<Expense>>
    suspend fun getUnsyncedExpenses(): List<Expense>
}

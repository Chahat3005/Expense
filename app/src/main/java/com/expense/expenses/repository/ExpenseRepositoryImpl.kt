package com.expense.expenses.repository

import com.expense.expenses.data.local.entities.Expense
import com.expense.expenses.data.local.ExpenseDao

import kotlinx.coroutines.flow.Flow

class ExpenseRepositoryImpl(
    private val dao: ExpenseDao,
) : ExpenseRepository {

    override suspend fun addExpense(expense: Expense) {
        dao.insertExpense(expense)
    }

    override suspend fun deleteExpense(expense: Expense) {
        dao.deleteExpense(expense)
    }

    override fun getExpensesBetween(from: Long, to: Long) = dao.getExpensesBetween(from, to)
    override fun getExpensesByCategory(category: String) = dao.getExpensesByCategory(category)
    override suspend fun getUnsyncedExpenses() = dao.getUnsyncedExpenses()
    suspend fun markAsSynced(expenseId: Int) = dao.updateSynced(expenseId, true)

    override fun getExpenses(): Flow<List<Expense>> = dao.getAllExpenses()

}


class AddExpenseUseCase(private val repo: ExpenseRepository) {
    suspend operator fun invoke(expense: Expense) = repo.addExpense(expense)
}

class DeleteExpenseUseCase(private val repo: ExpenseRepository) {
    suspend operator fun invoke(expense: Expense) = repo.deleteExpense(expense)
}

class GetExpensesUseCase(private val repo: ExpenseRepository) {
    operator fun invoke() = repo.getExpenses()
}



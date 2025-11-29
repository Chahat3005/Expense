package com.expense.expenses.viewmodel
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ExpenseState(
    val expenses: List<Expense> = emptyList(),
    val total: Double = 0.0,
    val budgetExceeded: Boolean = false,
    val exportPath: String? = null,
)

class ExpenseViewModel(
    private val expenseRepository: ExpenseRepository,
    private val addExp: AddExpenseUseCase,
    private val getExp: GetExpensesUseCase,
    private val deleteExp: DeleteExpenseUseCase,
    private val repo: ExpenseRepositoryImpl,
) : ViewModel() {

    private val _state = MutableStateFlow(ExpenseState())
    val state = _state.asStateFlow()

    var budgetLimit by mutableStateOf(0.0)
        private set

    init {
        observeAllExpenses()

    }

    private fun observeAllExpenses() {
        viewModelScope.launch {
            getExp().collect { list ->
                _state.update {
                    it.copy(
                        expenses = list,
                        total = list.sumOf { exp -> exp.amount }
                    )
                }
                checkBudget(list)
            }
        }
    }

    private fun checkBudget(list: List<Expense>) {
        val budgetIsExceeded = budgetLimit > 0 && list.sumOf { it.amount } > budgetLimit
        _state.update { it.copy(budgetExceeded = budgetIsExceeded) }
    }


    fun addExpense(title: String, amount: Double, category: String) {
        viewModelScope.launch {
            val newExpense = Expense(title = title, amount = amount, category = category)
            addExp(newExpense)
        }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch {
            deleteExp(expense)
        }
    }

    fun updateBudgetLimit(limit: Double) {
        budgetLimit = limit
        viewModelScope.launch {
            getExp().firstOrNull()?.let { checkBudget(it) }
        }
    }


    fun getExpensesBetween(from: Long, to: Long): Flow<List<Expense>> {
        return repo.getExpensesBetween(from, to)
    }

    fun getExpensesByCategory(category: String): Flow<List<Expense>> {
        return repo.getExpensesByCategory(category)
}


//    private suspend fun signInAndSync() {
//        val user = FirebaseSyncManager.signInAnonymously()
//        if (user != null) {
//            val unsynced = repo.getUnsyncedExpenses()
//            unsynced.forEach { expense ->
//                val remoteId = FirebaseSyncManager.pushExpense(expense)
//                if (remoteId != null) {
//                    repo.markAsSynced(expense.id)
//                }
//            }
//        }
//    }

    fun exportExpensesToPdf(context: Context, list: List<Expense>, filename: String = "expenses.pdf") {
        viewModelScope.launch(Dispatchers.IO) {
             val pdfPath = PdfExporter.export(context, list, filename)
             _state.update { it.copy(exportPath = pdfPath) }
        }
    }
}
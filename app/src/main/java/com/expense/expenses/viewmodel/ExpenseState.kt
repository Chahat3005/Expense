//package com.brucode.expenses.viewmodel
//
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.setValue
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.brucode.expenses.data.local.entities.Expense
//import com.brucode.expenses.firebase.FirebaseSyncManager
//import com.brucode.expenses.repository.AddExpenseUseCase
//import com.brucode.expenses.repository.DeleteExpenseUseCase
//import com.brucode.expenses.repository.ExpenseRepositoryImpl
//import com.brucode.expenses.repository.GetExpensesUseCase
//import kotlinx.coroutines.flow.*
//import kotlinx.coroutines.launch
//
//data class ExpenseState(
//    val expenses: List<Expense> = emptyList(),
//    val total: Double = 0.0,
//    val budgetExceeded: Boolean
//)
//
//class ExpenseViewModels(
//    private val addExp: AddExpenseUseCase,
//    private val getExp: GetExpensesUseCase,
//    private val deleteExp: DeleteExpenseUseCase,
//    private val repo: ExpenseRepositoryImpl
//) : ViewModel() {
//
//    private val _state = MutableStateFlow(ExpenseState(budgetExceeded = true))
//    val state = _state.asStateFlow()
//
//    var budgetLimit by mutableStateOf(0.0)
//        private set
//
//    init {
//        observeAll()
//        viewModelScope.launch { signInAndSync() }
//    }
//
//    private fun observeAll() {
//        viewModelScope.launch {
//            getExp().collect { list ->
//                _state.value = ExpenseState(
//                    expenses = list,
//                    total = list.sumOf { it.amount },
//                    budgetExceeded = true
//                )
//                checkBudget(list)
//            }
//        }
//    }
//    private fun checkBudget(list: List<Expense>) {
//        if (budgetLimit > 0 && list.sumOf { it.amount } > budgetLimit) {
//            _state.update { it.copy(budgetExceeded = true) }
//        } else {
//            _state.update { it.copy(budgetExceeded = false) }
//        }
//    }
//    private suspend fun signInAndSync() {
//        val user = FirebaseSyncManager.signInAnonymously()
//        if (user != null) {
//            val unsynced = repo.getUnsyncedExpenses()
//            unsynced.forEach { e ->
//                val remoteId = FirebaseSyncManager.pushExpense(e)
//                if (remoteId != null) repo.markAsSynced(e.id) // mark local
//            }
//        }
//    }
//
//    fun addExpense(title: String, amount: Double, category: String) {
//        viewModelScope.launch {
//            addExp(Expense(title = title, amount = amount, category = category))
//        }
//    }
//
//    fun deleteExpense(expense: Expense) {
//        viewModelScope.launch {
//            deleteExp(expense)
//        }
//    }
//}

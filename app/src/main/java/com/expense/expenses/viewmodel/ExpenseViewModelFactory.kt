package com.expense.expenses.viewmodel

//class ExpenseViewModelFactory(
//    private val repository: ExpenseRepository,
//    private val repo: ExpenseRepositoryImpl
//) : ViewModelProvider.Factory {
//
//    @Suppress("UNCHECKED_CAST")
//    override fun <T : ViewModel> create(modelClass: Class<T>): T {
//        if (modelClass.isAssignableFrom(ExpenseViewModel::class.java)) {
//
//            val addExpenseUseCase = AddExpenseUseCase(repository)
//            val getExpensesUseCase = GetExpensesUseCase(repository)
//            val deleteExpenseUseCase = DeleteExpenseUseCase(repository)
//
//            return ExpenseViewModel(
//                expenseRepository = repository,
//                addExp = addExpenseUseCase,
//                getExp = getExpensesUseCase,
//                deleteExp = deleteExpenseUseCase,
//                repo = repo
//            ) as T
//        }
//        throw IllegalArgumentException("Unknown ViewModel class")
//    }
//}

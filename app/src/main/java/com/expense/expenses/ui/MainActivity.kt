package com.expense.expenses.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.expense.expenses.viewmodel.ExpenseViewModel
import com.expense.expenses.data.local.ExpenseDatabase
import com.expense.expenses.repository.AddExpenseUseCase
import com.expense.expenses.repository.DeleteExpenseUseCase
import com.expense.expenses.repository.ExpenseRepositoryImpl
import com.expense.expenses.repository.GetExpensesUseCase
import com.expense.expenses.ui.screens.AddExpenseScreen
import com.expense.expenses.ui.screens.ChartsScreen
import com.expense.expenses.ui.screens.ExpenseListScreen
import com.expense.expenses.ui.screens.FilterBar
import com.expense.expenses.ui.screens.SettingsScreen
import com.expense.expenses.ui.theme.ExpensesTheme

class MainActivity : ComponentActivity() {

    private val db by lazy {
        Room.databaseBuilder(
            applicationContext,
            ExpenseDatabase::class.java,
            "expenses.db"
        ).build()
    }

    private val vmFactory by lazy {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(ExpenseViewModel::class.java)) {
                    val repository = ExpenseRepositoryImpl(db.expenseDao())
                    val addExpenseUseCase = AddExpenseUseCase(repository)
                    val getExpensesUseCase = GetExpensesUseCase(repository)
                    val deleteExpenseUseCase = DeleteExpenseUseCase(repository)

                    @Suppress("UNCHECKED_CAST")
                    return ExpenseViewModel(
                        expenseRepository = repository,
                        addExp = addExpenseUseCase,
                        getExp = getExpensesUseCase,
                        deleteExp = deleteExpenseUseCase,
                        repo = repository
                    ) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ExpensesTheme {
                ExpensesApp(vmFactory = vmFactory)
            }
        }
    }
}

@Composable
fun ExpensesApp(vmFactory: ViewModelProvider.Factory) {
    val navController = rememberNavController()
    val vm: ExpenseViewModel = viewModel(factory = vmFactory)

    NavHost(navController, startDestination = "list") {
        composable("list") {
            ExpenseListScreen(
                viewModel = vm,
                onAddClick = { navController.navigate("add") },
                onChartsClick = { navController.navigate("charts") },
                onExportClick = {navController.navigate("setting")  })
        }
        composable("add") {
            AddExpenseScreen(viewModel = vm) {
                navController.popBackStack()
            }
        }
        composable("charts") {
            val state = vm.state.collectAsState().value
            ChartsScreen(expenses = state.expenses)
        }
        composable("setting") {
            SettingsScreen(vm = vm)
        }
        composable("filter") {
            FilterBar(onFilterSelected = { from, to, category ->
                 navController.popBackStack()
            })
        }
//        composable {
//            FilterBar(vm = vm)
////        }
    }
}

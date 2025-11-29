package com.expense.expenses.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.expense.expenses.data.local.entities.Expense

@Database(entities = [Expense::class], version = 1)
abstract class ExpenseDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
}
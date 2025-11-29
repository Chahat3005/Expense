package com.expense.expenses.firebase

import com.expense.expenses.data.local.entities.Expense
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.tasks.await

object FirebaseSyncManager {
    private val auth = FirebaseAuth.getInstance()
    private val firestore = Firebase.firestore // FirebaseFirestore.getInstance()

    fun currentUserId(): String? = auth.currentUser?.uid

    suspend fun signInAnonymously(): FirebaseUser? {
        return try {
            val result = auth.signInAnonymously().await()
            result.user
        } catch (e: Exception) { null }
    }

    suspend fun pushExpense(expense: Expense): String? {
        val uid = currentUserId() ?: return null
        val map = hashMapOf(
            "title" to expense.title,
            "amount" to expense.amount,
            "category" to expense.category,
            "date" to expense.date,
            "localId" to expense.id
        )
        return try {
            val doc = firestore.collection("users").document(uid).collection("expenses").add(map).await()
            doc.id
        } catch (e: Exception) { null }
    }

    // optional: fetch remote and return list
    suspend fun fetchRemoteExpenses(): List<Map<String, Any>> {
        val uid = currentUserId() ?: return emptyList()
        val snap = firestore.collection("users").document(uid).collection("expenses").get().await()
        return snap.documents.map { it.data!! }
    }
}

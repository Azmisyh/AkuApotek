package com.example.akuapotik

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class FirebaseHelper {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    // Fungsi Register
    fun registerUser(email: String, password: String, callback: (Boolean, String?) -> Unit) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    // Simpan user ke Firebase Realtime Database (opsional)
                    val uid = auth.currentUser?.uid
                    val userMap = mapOf("email" to email)
                    if (uid != null) {
                        FirebaseFirestore.getInstance().collection("users").document(uid).set(userMap) // ✅ Firestore

                    }
                    callback(true, null)
                } else {
                    callback(false, task.exception?.message)
                }
            }
    }

    // Fungsi Login
    fun loginUser(email: String, password: String, callback: (Boolean, String?) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    callback(true, null)
                } else {
                    callback(false, task.exception?.message)
                }
            }
    }

    fun logoutUser() {
        auth.signOut()
    }

    fun isUserLoggedIn(): Boolean {
        return auth.currentUser != null
    }

    fun getCurrentUserEmail(): String? {
        return auth.currentUser?.email
    }
}

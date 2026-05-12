package com.example.localstorageapp.utils

import android.content.Context
import android.content.SharedPreferences

class SharedPrefManager private constructor(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)

    companion object {
        @Volatile
        private var INSTANCE: SharedPrefManager? = null

        fun getInstance(context: Context): SharedPrefManager {
            return INSTANCE ?: synchronized(this) {
                val instance = SharedPrefManager(context.applicationContext)
                INSTANCE = instance
                instance
            }
        }
    }

    fun saveUser(fullName: String, email: String, password: String) {
        prefs.edit().apply {
            putString("fullName", fullName)
            putString("email", email)
            putString("password", password)
            apply()
        }
    }

    fun getName(): String? {
        return prefs.getString("fullName", null)
    }

    fun getEmail(): String? {
        return prefs.getString("email", null)
    }

    fun getPassword(): String? {
        return prefs.getString("password", null)
    }

    fun setLoggedIn(isLoggedIn: Boolean) {
        prefs.edit().putBoolean("isLoggedIn", isLoggedIn).apply()
    }

    fun isLoggedIn(): Boolean {
        return prefs.getBoolean("isLoggedIn", false)
    }

    fun setCurrentUser(email: String) {
        prefs.edit().putString("currentUser", email).apply()
    }

    fun getCurrentUser(): String? {
        return prefs.getString("currentUser", null)
    }

    fun clear() {
        prefs.edit().clear().apply()
    }
}
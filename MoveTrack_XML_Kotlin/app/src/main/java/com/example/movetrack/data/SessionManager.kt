package com.example.movetrack.data

import android.content.Context

class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("movetrack_session", Context.MODE_PRIVATE)

    fun saveLogin(username: String) {
        prefs.edit()
            .putBoolean("IS_LOGGED_IN", true)
            .putString("USERNAME", username)
            .apply()
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean("IS_LOGGED_IN", false)

    fun getUsername(): String = prefs.getString("USERNAME", "demo") ?: "demo"

    fun logout() {
        prefs.edit().clear().apply()
    }
}

package com.example.movetrack

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.movetrack.data.SessionManager

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val session = SessionManager(this)
        if (session.isLoggedIn()) {
            goToDashboard()
            return
        }

        setContentView(R.layout.activity_login)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<com.google.android.material.button.MaterialButton>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val username = etUsername.text?.toString()?.trim().orEmpty()
            val password = etPassword.text?.toString().orEmpty()

            etUsername.error = null
            etPassword.error = null

            if (username.isEmpty()) {
                etUsername.error = "Username wajib diisi"
                etUsername.requestFocus()
                return@setOnClickListener
            }
            if (password.isEmpty()) {
                etPassword.error = "Password wajib diisi"
                etPassword.requestFocus()
                return@setOnClickListener
            }

            if (username != DEMO_USERNAME || password != DEMO_PASSWORD) {
                etPassword.error = "Username atau password salah"
                etPassword.requestFocus()
                etPassword.selectAll()
                Toast.makeText(this, "Periksa kembali username dan password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            session.saveLogin(username)
            goToDashboard()
        }
    }

    private fun goToDashboard() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    private companion object {
        const val DEMO_USERNAME = "demo"
        const val DEMO_PASSWORD = "demo123"
    }
}

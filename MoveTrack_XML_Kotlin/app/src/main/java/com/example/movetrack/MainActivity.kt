package com.example.movetrack

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.movetrack.data.ApiClient
import com.example.movetrack.data.SessionManager
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (!SessionManager(this).isLoggedIn()) {
            val intent = Intent(this, LoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
            finish()
            return
        }

        setContentView(R.layout.activity_main)

        showCurrentDate()
        setupActions()
    }

    override fun onResume() {
        super.onResume()
        if (SessionManager(this).isLoggedIn()) {
            loadDashboardData()
        }
    }

    private fun showCurrentDate() {
        val dateFormat = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale("id", "ID"))
        val tvToday = findViewById<TextView>(R.id.tvToday)
        tvToday.text = dateFormat.format(Date()).uppercase(Locale("id", "ID"))
    }

    private fun loadDashboardData() {
        lifecycleScope.launch {
            try {
                val response = ApiClient.service.getActivities()
                val items = response.data
                val count = items.size
                val totalDuration = items.sumOf { it.durationMinutes }
                val avgDuration = if (count > 0) totalDuration / count else 0
                val favorite = items.groupingBy { it.category }
                    .eachCount()
                    .maxByOrNull { it.value }?.key ?: "-"

                findViewById<TextView>(R.id.tvActivityCount).text = count.toString()
                findViewById<TextView>(R.id.tvTotalDuration).text = totalDuration.toString()
                findViewById<TextView>(R.id.tvAverageDuration).text = avgDuration.toString()
                findViewById<TextView>(R.id.tvFavoriteActivity).text = favorite
            } catch (e: Exception) {
                Toast.makeText(
                    this@MainActivity,
                    "Tidak dapat memuat data MySQL. Pastikan server aktif.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun setupActions() {
        findViewById<ExtendedFloatingActionButton>(R.id.fabAddActivity)
            .setOnClickListener {
                startActivity(Intent(this, ActivityFormActivity::class.java))
            }

        findViewById<TextView>(R.id.tvSeeAll).setOnClickListener {
            startActivity(Intent(this, ActivityListActivity::class.java))
        }

        findViewById<com.google.android.material.button.MaterialButton>(R.id.btnLogout)
            .setOnClickListener { showLogoutDialog() }
    }

    private fun showLogoutDialog() {
        AlertDialog.Builder(this)
            .setTitle("Logout")
            .setMessage("Keluar dari akun sekarang?")
            .setPositiveButton("Ya") { _, _ ->
                SessionManager(this).logout()
                val intent = Intent(this, LoginActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                }
                startActivity(intent)
                finish()
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}

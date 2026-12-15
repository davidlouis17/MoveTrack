package com.example.movetrack

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.movetrack.data.ApiClient
import kotlinx.coroutines.launch

class ActivityDetailActivity : AppCompatActivity() {

    private var activityId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        activityId = intent.getIntExtra("ACTIVITY_ID", -1)

        findViewById<Button>(R.id.btnEdit).setOnClickListener {
            val i = Intent(this, ActivityFormActivity::class.java)
            i.putExtra("ACTIVITY_ID", activityId)
            startActivity(i)
        }

        findViewById<Button>(R.id.btnDelete).setOnClickListener {
            lifecycleScope.launch {
                try {
                    val res = ApiClient.service.deleteActivity(activityId)
                    if (res.status == "success") {
                        Toast.makeText(this@ActivityDetailActivity, "Aktivitas dihapus", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@ActivityDetailActivity, "Gagal menghapus data", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if (activityId != -1) loadDetail()
    }

    private fun loadDetail() {
        lifecycleScope.launch {
            try {
                val item = ApiClient.service.getActivity(activityId).data ?: return@launch
                findViewById<TextView>(R.id.tvDetailTitle).text = item.title
                findViewById<TextView>(R.id.tvDetailCategory).text = "Kategori: ${item.category}"
                findViewById<TextView>(R.id.tvDetailDuration).text = "Durasi: ${item.durationMinutes} menit"
                findViewById<TextView>(R.id.tvDetailCalories).text = "Kalori: ${item.calories} kkal"
                findViewById<TextView>(R.id.tvDetailDate).text = "Tanggal: ${item.activityDate}"
                findViewById<TextView>(R.id.tvDetailNotes).text = "Catatan: ${item.notes.ifEmpty { "-" }}"
            } catch (_: Exception) {}
        }
    }
}

package com.example.movetrack

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.movetrack.data.ApiClient
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ActivityFormActivity : AppCompatActivity() {

    private var editId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etCategory = findViewById<EditText>(R.id.etCategory)
        val etDuration = findViewById<EditText>(R.id.etDuration)
        val etCalories = findViewById<EditText>(R.id.etCalories)
        val etDate = findViewById<EditText>(R.id.etDate)
        val etNotes = findViewById<EditText>(R.id.etNotes)
        val btnSave = findViewById<Button>(R.id.btnSave)

        val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        etDate.setText(today)

        editId = intent.getIntExtra("ACTIVITY_ID", -1)
        if (editId != -1) {
            btnSave.text = "Update Aktivitas"
            lifecycleScope.launch {
                try {
                    val item = ApiClient.service.getActivity(editId).data
                    if (item != null) {
                        etTitle.setText(item.title)
                        etCategory.setText(item.category)
                        etDuration.setText(item.durationMinutes.toString())
                        etCalories.setText(item.calories.toString())
                        etDate.setText(item.activityDate)
                        etNotes.setText(item.notes)
                    }
                } catch (_: Exception) {}
            }
        }

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val category = etCategory.text.toString().trim().ifEmpty { "Walking" }
            val duration = etDuration.text.toString().toIntOrNull() ?: 0
            val calories = etCalories.text.toString().toIntOrNull() ?: 0
            val date = etDate.text.toString().trim().ifEmpty { today }
            val notes = etNotes.text.toString().trim()

            if (title.isEmpty() || duration <= 0) {
                Toast.makeText(this, "Judul dan durasi wajib diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    val res = if (editId == -1) {
                        ApiClient.service.createActivity(title, category, duration, calories, date, notes)
                    } else {
                        ApiClient.service.updateActivity(editId, title, category, duration, calories, date, notes)
                    }
                    if (res.status == "success") {
                        Toast.makeText(this@ActivityFormActivity, "Data tersimpan ke MySQL", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(this@ActivityFormActivity, res.message, Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@ActivityFormActivity, "Error: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}

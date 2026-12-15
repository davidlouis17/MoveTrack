package com.example.movetrack

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.movetrack.data.ApiClient
import kotlinx.coroutines.launch

class ActivityListActivity : AppCompatActivity() {

    private lateinit var adapter: ActivityAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        val rv = findViewById<RecyclerView>(R.id.rvActivities)
        rv.layoutManager = LinearLayoutManager(this)
        adapter = ActivityAdapter(emptyList()) { item ->
            val intent = Intent(this, ActivityDetailActivity::class.java)
            intent.putExtra("ACTIVITY_ID", item.id)
            startActivity(intent)
        }
        rv.adapter = adapter

        findViewById<Button>(R.id.btnAddFromList).setOnClickListener {
            startActivity(Intent(this, ActivityFormActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadList()
    }

    private fun loadList() {
        lifecycleScope.launch {
            try {
                val res = ApiClient.service.getActivities()
                adapter.updateData(res.data)
            } catch (e: Exception) {
                Toast.makeText(this@ActivityListActivity, "Gagal memuat daftar dari MySQL", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

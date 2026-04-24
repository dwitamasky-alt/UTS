package com.example.seminarapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.seminarapp.databinding.ActivityMainBinding // SESUAIKAN

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val npmUser = intent.getStringExtra("NAMA_USER")
        if (npmUser != null) {
            binding.tvWelcome.text = "NPM: $npmUser"
        }


        binding.menuSeminar.setOnClickListener {
            val intent = Intent(this, FormActivity::class.java)
            startActivity(intent)
        }


        binding.menuToken.setOnClickListener {
            Toast.makeText(this, "Fitur Ambil Token akan segera hadir", Toast.LENGTH_SHORT).show()
        }


        binding.menuElearning.setOnClickListener {
            Toast.makeText(this, "Membuka Modul E-Learning...", Toast.LENGTH_SHORT).show()
        }


        binding.menuJadwal.setOnClickListener {
            Toast.makeText(this, "Jadwal Kuliah belum tersedia untuk semester ini", Toast.LENGTH_SHORT).show()
        }
    }
}
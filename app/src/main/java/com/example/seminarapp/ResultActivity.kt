package com.example.seminarapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.seminarapp.databinding.ActivityResultBinding // SESUAIKAN

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val nama = intent.getStringExtra("NAMA")
        val email = intent.getStringExtra("EMAIL")
        val phone = intent.getStringExtra("PHONE")
        val gender = intent.getStringExtra("GENDER")
        val seminar = intent.getStringExtra("SEMINAR")


        binding.tvResNama.text = "Nama: $nama"
        binding.tvResEmail.text = "Email: $email"
        binding.tvResPhone.text = "Nomor HP: $phone"
        binding.tvResGender.text = "Jenis Kelamin: $gender"
        binding.tvResSeminar.text = "Seminar yang dipilih: $seminar"

        // Tombol kembali ke utama
        binding.btnKembali.setOnClickListener {

            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }
}
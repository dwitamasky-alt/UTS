package com.example.seminarapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.seminarapp.databinding.ActivityRegisterBinding // SESUAIKAN

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmitRegister.setOnClickListener {
            val npm = binding.etRegNpm.text.toString().trim()
            val nama = binding.etRegNama.text.toString().trim()
            val pass = binding.etRegPassword.text.toString().trim()

            if (npm.isNotEmpty() && nama.isNotEmpty() && pass.isNotEmpty()) {
                Toast.makeText(this, "Registrasi Berhasil! Silakan Login.", Toast.LENGTH_LONG).show()
                finish()
            } else {
                Toast.makeText(this, "Semua data wajib diisi!", Toast.LENGTH_SHORT).show()
            }
        }

        binding.tvKembaliLogin.setOnClickListener {
            finish()
        }
    }
}
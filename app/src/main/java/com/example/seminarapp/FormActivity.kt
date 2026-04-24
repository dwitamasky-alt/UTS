package com.example.seminarapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.seminarapp.databinding.ActivityFormBinding // SESUAIKAN

class FormActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFormBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSpinner()
        setupRealtimeValidation()

        binding.btnSubmit.setOnClickListener {
            if (isValidData()) {
                showKonfirmasiDialog()
            }
        }


        binding.btnKembali.setOnClickListener {
            finish()
        }

    }

    private fun setupSpinner() {

        val listSeminar = arrayOf("Web Development", "Android Kotlin", "UI/UX Design", "Data Science", "Cyber Security")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listSeminar)
        binding.spinnerSeminar.adapter = adapter
    }

    private fun setupRealtimeValidation() {

        binding.etEmail.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val email = s.toString()
                if (!email.contains("@")) {
                    binding.tilEmail.error = "Email harus valid mengandung '@'"
                } else {
                    binding.tilEmail.error = null
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })


        binding.etPhone.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val phone = s.toString()
                if (!phone.startsWith("08")) {
                    binding.tilPhone.error = "Harus diawali dengan 08"
                } else if (phone.length < 10 || phone.length > 13) {
                    binding.tilPhone.error = "Panjang 10-13 digit"
                } else {
                    binding.tilPhone.error = null
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun isValidData(): Boolean {
        var isValid = true


        if (binding.etNama.text.toString().trim().isEmpty()) {
            binding.tilNama.error = "Nama wajib diisi"
            isValid = false
        } else {
            binding.tilNama.error = null
        }


        if (binding.etEmail.text.toString().isEmpty() || binding.tilEmail.error != null) isValid = false
        if (binding.etPhone.text.toString().isEmpty() || binding.tilPhone.error != null) isValid = false


        if (binding.rgGender.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Pilih Jenis Kelamin!", Toast.LENGTH_SHORT).show()
            isValid = false
        }


        if (!binding.cbSetuju.isChecked) {
            Toast.makeText(this, "Anda harus menyetujui data yang diinput!", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        return isValid
    }

    private fun showKonfirmasiDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Konfirmasi")
        builder.setMessage("Apakah data yang Anda isi sudah benar?")

        builder.setPositiveButton("Ya") { dialog, _ ->

            goToResultActivity()
            dialog.dismiss()
        }

        builder.setNegativeButton("Tidak") { dialog, _ ->

            dialog.dismiss()
        }

        val dialog = builder.create()
        dialog.show()
    }

    private fun goToResultActivity() {
        val gender = if (binding.rbLaki.isChecked) "Laki-laki" else "Perempuan"
        val seminar = binding.spinnerSeminar.selectedItem.toString()

        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra("NAMA", binding.etNama.text.toString())
        intent.putExtra("EMAIL", binding.etEmail.text.toString())
        intent.putExtra("PHONE", binding.etPhone.text.toString())
        intent.putExtra("GENDER", gender)
        intent.putExtra("SEMINAR", seminar)
        startActivity(intent)
        finish()
    }
}
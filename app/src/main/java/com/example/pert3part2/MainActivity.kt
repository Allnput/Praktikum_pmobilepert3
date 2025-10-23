package com.example.pert3part2

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.pert3part2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tombolSubmit.setOnClickListener {
            val nama = binding.inputNama.text.toString()
            val username = binding.inputUsername.text.toString()
            val umur = binding.inputUmur.text.toString()
            val email = binding.inputEmail.text.toString()
            val password = binding.inputPassword.text.toString()
            val konfirmasi = binding.inputKonfirmasi.text.toString()

            val jenisKelaminId = binding.grupKelamin.checkedRadioButtonId
            val jenisKelamin = if (jenisKelaminId != -1) {
                findViewById<RadioButton>(jenisKelaminId).text.toString()
            } else {
                "Belum dipilih"
            }

            if (nama.isEmpty() || username.isEmpty() || umur.isEmpty() ||
                email.isEmpty() || password.isEmpty() || konfirmasi.isEmpty()
            ) {
                Toast.makeText(this, "Harap isi semua data!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != konfirmasi) {
                Toast.makeText(this, "Kata sandi tidak cocok!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Kirim data ke HasilActivity
            val intent = Intent(this, HasilActivity::class.java)
            intent.putExtra("nama", nama)
            intent.putExtra("username", username)
            intent.putExtra("umur", umur)
            intent.putExtra("email", email)
            intent.putExtra("kelamin", jenisKelamin)
            startActivity(intent)
        }
    }
}

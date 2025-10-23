package com.example.pert3part2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pert3part2.databinding.ActivityHasilBinding

class HasilActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHasilBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHasilBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data dari intent
        val nama = intent.getStringExtra("nama")
        val username = intent.getStringExtra("username")
        val umur = intent.getStringExtra("umur")
        val email = intent.getStringExtra("email")
        val kelamin = intent.getStringExtra("kelamin")

        // Tampilkan ke TextView
        binding.tampilNama.text = "Full Name: $nama"
        binding.tampilUsername.text = "Username: $username"
        binding.tampilUmur.text = "Age: $umur"
        binding.tampilEmail.text = "Email: $email"
        binding.tampilKelamin.text = "Gender: $kelamin"
    }
}

package com.aaron.aaronfafa

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val etFullname = findViewById<EditText>(R.id.etFullname)
        val btnRegister = findViewById<Button>(R.id.btnRegister)


        btnRegister.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val confirm = etConfirmPassword.text.toString().trim()
            val fullname = etFullname.text.toString().trim()

            if (username.isEmpty() || password.isEmpty() || confirm.isEmpty() || fullname.isEmpty()) {
                Toast.makeText(this, "Warning: Semua kolom wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirm) {
                etConfirmPassword.error = "Password tidak cocok!"
                Toast.makeText(this, "Warning: Konfirmasi password salah", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sharedPref = getSharedPreferences("UserAccount", MODE_PRIVATE)
            val editor = sharedPref.edit()
            editor.putString("REG_USER", username)
            editor.putString("REG_PASS", password)
            editor.putString("REG_NAME", fullname)
            editor.apply()

            Toast.makeText(this, "Berhasil Terdaftar!", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}
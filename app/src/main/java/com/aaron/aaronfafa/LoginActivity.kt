package com.aaron.aaronfafa

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etLoginUsername = findViewById<EditText>(R.id.etLoginUsername)
        val etLoginPassword = findViewById<EditText>(R.id.etLoginPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        val sharedPref = getSharedPreferences("UserAccount", MODE_PRIVATE)
        val registeredUser = sharedPref.getString("REG_USER", null)
        val registeredPass = sharedPref.getString("REG_PASS", null)
        val registeredName = sharedPref.getString("REG_NAME", null)

        btnLogin.setOnClickListener {
            val usernameInput = etLoginUsername.text.toString().trim()
            val passwordInput = etLoginPassword.text.toString().trim()

            if (usernameInput.isEmpty() || passwordInput.isEmpty()) {
                Toast.makeText(this, "Warning: Username dan Password harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            if (usernameInput == registeredUser && passwordInput == registeredPass) {
                Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, WelcomeActivity::class.java)

                intent.putExtra("USER_FULLNAME", registeredName)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Warning: Akun tidak ditemukan atau Password salah", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
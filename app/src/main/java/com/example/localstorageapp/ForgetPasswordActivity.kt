package com.example.localstorageapp

import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.localstorageapp.utils.SharedPrefManager
import com.google.android.material.textfield.TextInputEditText

class ForgetPasswordActivity : AppCompatActivity() {

    private lateinit var etEmail: TextInputEditText
    private lateinit var btnReset: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var tvBackToLogin: TextView
    private lateinit var sharedPrefManager: SharedPrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)  // Make sure this matches your XML filename

        sharedPrefManager = SharedPrefManager.getInstance(this)
        initViews()
        setupClickListeners()
    }

    private fun initViews() {
        etEmail = findViewById(R.id.etEmail)
        btnReset = findViewById(R.id.btnReset)
        progressBar = findViewById(R.id.progressBar)
        tvBackToLogin = findViewById(R.id.tvBackToLogin)
    }

    private fun setupClickListeners() {
        btnReset.setOnClickListener { resetPassword() }
        tvBackToLogin.setOnClickListener { finish() }
    }

    private fun resetPassword() {
        val email = etEmail.text.toString().trim()

        if (email.isEmpty()) {
            etEmail.error = "Email is required"
            return
        }

        if (!isValidEmail(email)) {
            etEmail.error = "Invalid email format"
            return
        }

        progressBar.visibility = ProgressBar.VISIBLE

        val registeredEmail = sharedPrefManager.getEmail()

        if (email == registeredEmail) {
            val defaultPassword = "password123"
            sharedPrefManager.saveUser(
                sharedPrefManager.getName() ?: "User",
                email,
                defaultPassword
            )

            Toast.makeText(
                this,
                "Password reset successfully! New password: $defaultPassword\nPlease change it after login.",
                Toast.LENGTH_LONG
            ).show()
            finish()
        } else {
            Toast.makeText(this, "Email not found! Please register first.", Toast.LENGTH_SHORT).show()
        }

        progressBar.visibility = ProgressBar.GONE
    }

    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}
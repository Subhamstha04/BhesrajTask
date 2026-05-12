package com.example.localstorageapp

import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.localstorageapp.utils.SharedPrefManager
import com.google.android.material.textfield.TextInputEditText

class RegisterActivity : AppCompatActivity() {

    private lateinit var etFullName: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var etConfirmPassword: TextInputEditText
    private lateinit var btnRegister: Button
    private lateinit var tvLogin: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var sharedPrefManager: SharedPrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        sharedPrefManager = SharedPrefManager.getInstance(this)
        initViews()
        setupClickListeners()
    }

    private fun initViews() {
        etFullName = findViewById(R.id.etFullName)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        btnRegister = findViewById(R.id.btnRegister)
        tvLogin = findViewById(R.id.tvLogin)
        progressBar = findViewById(R.id.progressBar)
    }

    private fun setupClickListeners() {
        btnRegister.setOnClickListener { performRegistration() }
        tvLogin.setOnClickListener { finish() }
    }

    private fun performRegistration() {
        val fullName = etFullName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()
        val confirmPassword = etConfirmPassword.text.toString().trim()

        when {
            fullName.isEmpty() -> {
                etFullName.error = "Full name is required"
                return
            }
            email.isEmpty() -> {
                etEmail.error = "Email is required"
                return
            }
            !isValidEmail(email) -> {
                etEmail.error = "Invalid email format"
                return
            }
            password.isEmpty() -> {
                etPassword.error = "Password is required"
                return
            }
            password.length < 6 -> {
                etPassword.error = "Password must be at least 6 characters"
                return
            }
            confirmPassword.isEmpty() -> {
                etConfirmPassword.error = "Please confirm password"
                return
            }
            password != confirmPassword -> {
                etConfirmPassword.error = "Passwords do not match"
                return
            }
        }

        progressBar.visibility = ProgressBar.VISIBLE

        val existingEmail = sharedPrefManager.getEmail()
        if (email == existingEmail) {
            Toast.makeText(this, "Email already registered! Please login.", Toast.LENGTH_SHORT).show()
            progressBar.visibility = ProgressBar.GONE
            return
        }

        sharedPrefManager.saveUser(fullName, email, password)

        Toast.makeText(this, "Registration Successful! Please login.", Toast.LENGTH_LONG).show()
        progressBar.visibility = ProgressBar.GONE
        finish()
    }

    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}
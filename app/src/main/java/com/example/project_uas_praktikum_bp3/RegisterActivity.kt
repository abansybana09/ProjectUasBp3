package com.example.project_uas_praktikum_bp3

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.MotionEvent
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterActivity : AppCompatActivity() {

    private lateinit var etNamaLengkap: EditText
    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var etKonfirmasiPassword: EditText
    private lateinit var btnRegister: Button
    private lateinit var tvLogin: TextView
    private lateinit var sharedPreferences: SharedPreferences

    companion object {
        const val PREF_NAME = "UserPrefs"
        const val KEY_NAMA_LENGKAP = "namaLengkap"
        const val KEY_USERNAME = "username"
        const val KEY_PASSWORD = "password"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        sharedPreferences = getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

        initViews()
        setupListeners()
    }

    private fun initViews() {
        etNamaLengkap = findViewById(R.id.et_nama_lengkap)
        etUsername = findViewById(R.id.et_username)
        etPassword = findViewById(R.id.et_password)
        etKonfirmasiPassword = findViewById(R.id.et_konfirmasi_password)
        btnRegister = findViewById(R.id.btn_register)
        tvLogin = findViewById(R.id.tv_login)
    }

    private fun setupListeners() {
        btnRegister.setOnClickListener {
            val namaLengkap = etNamaLengkap.text.toString().trim()
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val konfirmasiPassword = etKonfirmasiPassword.text.toString().trim()

            if (validateInput(namaLengkap, username, password, konfirmasiPassword)) {
                // Save user data
                sharedPreferences.edit().apply {
                    putString(KEY_NAMA_LENGKAP, namaLengkap)
                    putString(KEY_USERNAME, username)
                    putString(KEY_PASSWORD, password)
                    apply()
                }
                Toast.makeText(this, "Registrasi berhasil! Silakan login.", Toast.LENGTH_SHORT).show()
                navigateToLogin()
            }
        }

        tvLogin.setOnClickListener {
            navigateToLogin()
        }
    }

    private fun validateInput(
        namaLengkap: String,
        username: String,
        password: String,
        konfirmasiPassword: String
    ): Boolean {
        if (namaLengkap.isEmpty()) {
            etNamaLengkap.error = "Nama lengkap tidak boleh kosong"
            etNamaLengkap.requestFocus()
            return false
        }
        if (username.isEmpty()) {
            etUsername.error = "Username tidak boleh kosong"
            etUsername.requestFocus()
            return false
        }
        if (username.length < 3) {
            etUsername.error = "Username minimal 3 karakter"
            etUsername.requestFocus()
            return false
        }
        if (password.isEmpty()) {
            etPassword.error = "Password tidak boleh kosong"
            etPassword.requestFocus()
            return false
        }
        if (password.length < 4) {
            etPassword.error = "Password minimal 4 karakter"
            etPassword.requestFocus()
            return false
        }
        if (konfirmasiPassword.isEmpty()) {
            etKonfirmasiPassword.error = "Konfirmasi password tidak boleh kosong"
            etKonfirmasiPassword.requestFocus()
            return false
        }
        if (password != konfirmasiPassword) {
            etKonfirmasiPassword.error = "Password tidak sama"
            etKonfirmasiPassword.requestFocus()
            return false
        }
        return true
    }

    private fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }

    override fun dispatchTouchEvent(ev: MotionEvent?): Boolean {
        if (currentFocus != null) {
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(currentFocus!!.windowToken, 0)
            currentFocus!!.clearFocus()
        }
        return super.dispatchTouchEvent(ev)
    }
}

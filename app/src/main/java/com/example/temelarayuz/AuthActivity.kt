package com.example.temelarayuz

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.util.Patterns
import androidx.appcompat.app.AppCompatActivity
import com.example.temelarayuz.databinding.ActivityAuthBinding

/**
 * ÖZELLİK A — Kimlik Doğrulama (Giriş / Kayıt Ol) — İsteğe Bağlı Modül
 *
 * Bu sınıf İSTEĞE BAĞLIDIR. Uygulamanız giriş/kayıt gerektirmiyorsa
 * bu dosyayı ve activity_auth.xml'i güvenle silebilirsiniz.
 * Silerseniz AndroidManifest.xml'deki AuthActivity kaydını da kaldırın.
 */
class AuthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAuthBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        // Karanlık mod tercihini uygula (super.onCreate'dan ÖNCE)
        ThemeManager.applySavedTheme(this)

        super.onCreate(savedInstanceState)
        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Giriş Yap butonu
        binding.loginButton.setOnClickListener {
            val email = binding.loginEmailEdit.text?.toString().orEmpty().trim()
            val password = binding.loginPasswordEdit.text?.toString().orEmpty().trim()

            if (!validateInputs(email, password)) {
                return@setOnClickListener
            }

            // Burada gerçek giriş işlemi (API çağrısı, Firebase Auth vb.) yapılacak
            welcomeUser(email)
        }

        // Kayıt Ol butonu
        binding.registerButton.setOnClickListener {
            // Kayıt işlemi için ilgili ekrana geçiş veya API çağrısı
        }

        // Şifremi Unuttum
        binding.loginForgot.setOnClickListener {
            // Şifre sıfırlama ekranına geçiş
        }
    }

    private fun validateInputs(email: String, password: String): Boolean {
        if (email.isEmpty()) {
            binding.loginEmailLayout.error = getString(R.string.auth_error_email_empty)
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.loginEmailLayout.error = getString(R.string.auth_error_email_invalid)
            return false
        }
        binding.loginEmailLayout.error = null

        if (password.isEmpty()) {
            binding.loginPasswordLayout.error = getString(R.string.auth_error_password_empty)
            return false
        }
        if (password.length < 6) {
            binding.loginPasswordLayout.error = getString(R.string.auth_error_password_short)
            return false
        }
        binding.loginPasswordLayout.error = null

        return true
    }

    private fun welcomeUser(email: String?) {
        val welcomeMessage = getString(R.string.welcome_back)
        // Gerçek uygulama için: startActivity(Intent(this, MainActivity::class.java)); finish()
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}

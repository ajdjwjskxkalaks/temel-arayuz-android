package com.example.temelarayuz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.temelarayuz.databinding.FragmentFormBinding
import com.example.temelarayuz.R

/**
 * Veri girişi form ekranı fragment'i.
 * Tüm giriş alanları TextInputLayout ile sarılmıştır; validasyon setError() ile yapılır.
 */
class FormFragment : Fragment() {

    private lateinit var binding: FragmentFormBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.formSubmitButton.setOnClickListener {
            if (validateForm()) {
                submitForm()
            }
        }

        binding.formCancelButton.setOnClickListener {
            clearForm()
        }
    }

    private fun validateForm(): Boolean {
        var isValid = true

        val name = binding.nameEditText.text.toString().trim()
        if (name.isEmpty()) {
            binding.nameLayout.error = getString(R.string.form_name_required)
            isValid = false
        } else {
            binding.nameLayout.error = null
        }

        val email = binding.emailEditText.text.toString().trim()
        if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.emailLayout.error = getString(R.string.form_email_invalid)
            isValid = false
        } else {
            binding.emailLayout.error = null
        }

        if (!binding.agreeCheckbox.isChecked) {
            isValid = false
        }

        return isValid
    }

    private fun submitForm() {
        // Burada Repository/ViewModel üzerinden veri gönderilecek
    }

    private fun clearForm() {
        binding.nameEditText.setText("")
        binding.emailEditText.setText("")
        binding.agreeCheckbox.isChecked = false
    }

    override fun onDestroyView() {
        super.onDestroyView()
    }
}

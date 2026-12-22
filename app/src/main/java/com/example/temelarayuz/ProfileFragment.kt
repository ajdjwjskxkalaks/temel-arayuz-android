package com.example.temelarayuz

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.temelarayuz.databinding.FragmentProfileBinding

/**
 * Hesap fragment'i.
 * Kullanıcı profil ayarları, çıkış yap ve hesap yönetimi ekranı.
 */
class ProfileFragment : Fragment() {

    private lateinit var binding: FragmentProfileBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.profileSettingsButton.setOnClickListener {
            // Ayarlar activity'sini aç
            startActivity(Intent(requireContext(), SettingsActivity::class.java))
        }

        binding.profileLogoutButton.setOnClickListener {
            // Gerçek çıkış işlemi: SharedPreferences'ı temizle ve UI'ı güncelle
            doLogout(requireContext())
        }
    }

    private fun doLogout(context: Context) {
        // Uygulama tercihlerini temizle (tema, dil, vb.)
        val prefs: SharedPreferences = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        prefs.edit().clear().apply()

        // UI'ı çıkış yapıldı durumuna getir
        binding.profileStatus.text = getString(R.string.profile_logged_out)
    }

    override fun onDestroyView() {
        super.onDestroyView()
    }
}

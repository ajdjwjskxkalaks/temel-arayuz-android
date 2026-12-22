package com.example.temelarayuz

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.preference.ListPreference
import androidx.preference.Preference
import androidx.preference.PreferenceFragmentCompat
import androidx.preference.SwitchPreferenceCompat
import com.example.temelarayuz.databinding.ActivitySettingsBinding
import com.example.temelarayuz.ThemeManager

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        // Karanlık mod tercihini uygula (super.onCreate'dan ÖNCE)
        ThemeManager.applySavedTheme(this)

        super.onCreate(savedInstanceState)

        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Preference fragment'ini yükle
        supportFragmentManager.beginTransaction()
            .replace(R.id.settings_frame, SettingsFragment())
            .commit()
    }

    /**
     * Ayarlar ekranı için Preference fragment'i.
     * activity_settings.xml'de tanımlanmış SwitchPreferenceCompat ve ListPreference'leri yönetir.
     */
    class SettingsFragment : PreferenceFragmentCompat() {

        override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
            setPreferencesFromResource(R.xml.preferences, rootKey)

            // Karanlık modSwitchPreference
            val darkModePref = findPreference<SwitchPreferenceCompat>("pref_dark_mode")
            darkModePref?.setOnPreferenceChangeListener { _, newValue ->
                val isEnabled = newValue as Boolean
                ThemeManager.setDarkMode(requireContext(), isEnabled)
                true
            }

            // Tema modu ListPreference
            val themeModePref = findPreference<ListPreference>("pref_theme_mode")
            themeModePref?.setOnPreferenceChangeListener { _, newValue ->
                val mode = newValue as String
                ThemeManager.setThemeMode(requireContext(), mode)
                true
            }

            // Çıkış yap Preference
            val logoutPref = findPreference<Preference>("pref_logout")
            logoutPref?.setOnPreferenceClickListener {
                ThemeManager.setThemeMode(requireContext(), ThemeManager.THEME_MODE_SYSTEM)
                requireActivity().finish()
                true
            }
        }
    }
}

package com.example.temelarayuz

import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.preference.Preference
import androidx.preference.PreferenceFragmentCompat
import com.example.temelarayuz.databinding.ActivitySettingsBinding
import com.example.temelarayuz.theme.ThemeManager

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Karanlık mod tercihini uygula
        ThemeManager.applySavedTheme(this)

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
    class SettingsFragment : PreferenceFragmentCompat(), SharedPreferences.OnSharedPreferenceChangeListener {

        private lateinit var prefs: SharedPreferences

        override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
            setPreferencesFromResource(R.xml.preferences, rootKey)

            prefs = preferenceManager.sharedPreferences
            prefs.registerOnSharedPreferenceChangeListener(this)

            // Mevcut tercihleri uygula (ekran açıldığında)
            val darkMode = prefs.getBoolean("pref_dark_mode", false)
            val themeMode = prefs.getString("pref_theme_mode", "system") ?: "system"

            ThemeManager.setDarkMode(requireContext(), darkMode)
            ThemeManager.setThemeMode(requireContext(), themeMode)
        }

        override fun onSharedPreferenceChanged(sharedPreferences: SharedPreferences, key: String) {
            when (key) {
                "pref_dark_mode" -> {
                    val isEnabled = sharedPreferences.getBoolean(key, false)
                    ThemeManager.setDarkMode(requireContext(), isEnabled)
                }
                "pref_theme_mode" -> {
                    val mode = sharedPreferences.getString(key, "system") ?: "system"
                    ThemeManager.setThemeMode(requireContext(), mode)
                }
            }
        }

        override fun onDestroy() {
            super.onDestroy()
            prefs.unregisterOnSharedPreferenceChangeListener(this)
        }
    }
}

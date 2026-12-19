package com.example.temelarayuz

import android.content.Context
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatDelegate

/**
 * Karanlık mod (dark mode) ve uygulama dilini yöneten yardımcı sınıf.
 * Tercihler SharedPreferences'ta saklanır.
 */
object ThemeManager {

    private const val PREF_NAME = "app_prefs"
    private const val KEY_THEME_MODE = "pref_theme_mode"
    private const val KEY_LOCALE = "app_locale"

    private val THEME_MODE_LIGHT = "light"
    private val THEME_MODE_DARK = "dark"
    private val THEME_MODE_SYSTEM = "system"

    /**
     * Kayıtlı temayı uygular. Activity'nin onCreate() içinde super.onCreate() dan
     * önce çağrılmalıdır.
     */
    fun applySavedTheme(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val themeMode = prefs.getString(KEY_THEME_MODE, THEME_MODE_SYSTEM)

        when (themeMode) {
            THEME_MODE_LIGHT -> AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_NO
            )
            THEME_MODE_DARK -> AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_YES
            )
            THEME_MODE_SYSTEM, else -> AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
            )
        }
    }

    /**
     * Tema modunu kaydeder ve uygular.
     * @param mode "light", "dark" veya "system"
     */
    fun setThemeMode(context: Context, mode: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_THEME_MODE, mode).apply()

        when (mode) {
            THEME_MODE_LIGHT -> AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_NO
            )
            THEME_MODE_DARK -> AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_YES
            )
            THEME_MODE_SYSTEM, else -> AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
            )
        }
    }

    /**
     * Kayıtlı tema modunu döndürür ("light", "dark" veya "system").
     */
    fun getSavedThemeMode(context: Context): String {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_THEME_MODE, THEME_MODE_SYSTEM) ?: THEME_MODE_SYSTEM
    }

    /**
     * Uygulama dilini kaydeder ve Locale ayarını uygular.
     * @param languageCode "tr", "en" vb.
     */
    fun setAppLanguage(context: Context, languageCode: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_LOCALE, languageCode).apply()

        val locale = java.util.Locale(languageCode)
        java.util.Locale.setDefault(locale)
        val config = context.resources.configuration
        config.setLocale(locale)
        context.resources.updateConfiguration(config, context.resources.displayMetrics)
    }

    /**
     * Kayıtlı uygulamaya dilini döndürür ("tr", "en" vb.).
     */
    fun getSavedLanguage(context: Context): String {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_LOCALE, "tr") ?: "tr"
    }

    /**
     * Tema tercihini sıfırlar (sistem ayarına döner).
     */
    fun resetThemeToSystem(context: Context) {
        setThemeMode(context, THEME_MODE_SYSTEM)
    }

    /**
     * Karanlık modu açar/kapatır ve tercihi kaydeder.
     * @param isEnabled true ise karanlık mod, false ise aydınlık mod
     */
    fun setDarkMode(context: Context, isEnabled: Boolean) {
        val mode = if (isEnabled) THEME_MODE_DARK else THEME_MODE_LIGHT
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_THEME_MODE, mode).apply()
        when (mode) {
            THEME_MODE_LIGHT -> AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_NO
            )
            THEME_MODE_DARK -> AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_YES
            )
            else -> AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
            )
        }
    }
}

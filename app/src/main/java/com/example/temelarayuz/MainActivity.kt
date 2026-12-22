package com.example.temelarayuz

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupWithNavController
import com.example.temelarayuz.databinding.ActivityMainBinding
import com.example.temelarayuz.ThemeManager
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        // Karanlık mod tercihini uygula (sistem / aydınlık / karanlık)
        // super.onCreate'dan ÖNCE çağrılmalı ki tema doğru uygulanabilsin
        ThemeManager.applySavedTheme(this)

        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // NavController'ı NavHostFragment üzerinden al
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.app_content_frame) as NavHostFragment
        navController = navHostFragment.navController

        // Üst çubuk (MaterialToolbar) ile NavController'ı bağla
        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.homeFragment,
                R.id.searchResultsFragment,
                R.id.detailFragment,
                R.id.formFragment,
                R.id.favoritesFragment,
                R.id.profileFragment,
                R.id.personFragment,
                R.id.vaultFragment,
                R.id.aiSettingsFragment
            )
        )
        binding.topAppBar.setupWithNavController(navController, appBarConfiguration)

        // Alt navigasyon ile NavController'ı bağla
        binding.bottomNavigation.setupWithNavController(navController)

        // FAB (isteğe bağlı) - form ekranına geçiş
        binding.fabAdd.setOnClickListener {
            // NavController ile form ekranına geçiş
            navController.navigate(R.id.formFragment)
        }
    }

    /**
     * Üst çubuk menü eylemlerini yönetir (Ayarlar, vb.)
     */
    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_settings -> {
                // Ayarlar activity'sini aç
                startActivity(Intent(this, SettingsActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    /**
     * Belirli bir fragment'e programatik geçiş yapar.
     */
    fun navigateTo(destinationId: Int) {
        navController.navigate(destinationId)
    }

    /**
     * Geri tuşu davranışını özelleştirmek istenirse buradan override edilebilir.
     */
    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}

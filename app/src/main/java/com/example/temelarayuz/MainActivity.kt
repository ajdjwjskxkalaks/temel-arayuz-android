package com.example.temelarayuz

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
        super.onCreate(savedInstanceState)

        // Karanlık mod tercihini uygula (sistem / aydınlık / karanlık)
        ThemeManager.applySavedTheme(this)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // NavController'ı NavHostFragment üzerinden al
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.app_content_frame) as NavHostFragment
        navController = navHostFragment.navController

        // Üst çubuk (MaterialToolbar) ile NavController'ı bağla
        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.detailFragment,
                R.id.formFragment,
                R.id.searchResultsFragment
            )
        )
        binding.topAppBar.setupWithNavController(navController, appBarConfiguration)

        // Alt navigasyon ile NavController'ı bağla
        binding.bottomNavigation.setupWithNavController(navController)

        // FAB (isteğe bağlı) - gerektiğinde MainViewModel ile bağlanabilir
        binding.fabAdd.setOnClickListener {
            // NavController ile form ekranına geçiş
            navController.navigate(R.id.formFragment)
        }
    }

    /**
     * Belirli bir fragment'e programatik geçiş yapar.
     * Özellik A (AuthActivity) gerekiyorsa buradan startActivity ile çağrılabilir.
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

package com.example.d11navapp

import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.d11navapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private lateinit var appBarConfiguration: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Set up the MaterialToolbar as the ActionBar
        setSupportActionBar(binding.toolbar)

        // 2. Get NavController from the NavHostFragment
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.navHostFragment) as NavHostFragment
        navController = navHostFragment.navController

        // 3. Define top-level destinations (show ☰ instead of ←)
        appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.homeFragment,
                R.id.searchFragment,
                R.id.profileFragment,
                R.id.settingsFragment
            ),
            binding.drawerLayout
        )

        // 4. Connect Toolbar to NavController (auto-updates title + nav icon)
        setupActionBarWithNavController(navController, appBarConfiguration)

        // 5. Connect NavigationView to NavController (auto-handles item clicks)
        binding.navigationView.setupWithNavController(navController)

        // 6. Close drawer when a nav item is selected
        binding.navigationView.setNavigationItemSelectedListener { menuItem ->
            menuItem.isChecked = true
            binding.drawerLayout.closeDrawers()
            when (menuItem.itemId) {
                R.id.homeFragment -> navController.navigate(R.id.homeFragment)
                R.id.searchFragment -> navController.navigate(R.id.searchFragment)
                R.id.profileFragment -> navController.navigate(R.id.profileFragment)
                R.id.settingsFragment -> navController.navigate(R.id.settingsFragment)
            }
            true
        }
    }

    // 7. Required: delegate Up/Back navigation to NavController
    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }

    // Show a toast (used by fragments for overflow menu actions)
    fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}

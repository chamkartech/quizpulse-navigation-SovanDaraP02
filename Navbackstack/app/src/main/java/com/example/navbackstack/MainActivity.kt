package com.example.navbackstack

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.navbackstack.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        // Get NavController from the NavHostFragment
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        // TitleFragment is top-level: no Up arrow shown there
        val appBarConfig = AppBarConfiguration(setOf(R.id.titleFragment))
        setupActionBarWithNavController(navController, appBarConfig)

        // Educational subtitle: shows the live back stack so students can SEE popUpTo working
        navController.addOnDestinationChangedListener { controller, _, _ ->
            updateBackStackSubtitle(controller)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp()
    }

    /**
     * Reads the current back stack via the public StateFlow API (Navigation 2.7+)
     * and displays it as the toolbar subtitle.
     *
     * Example: "Stack: [TitleFragment | GameWonFragment]"
     *
     * This makes the effect of popUpTo immediately visible to the student.
     */
    private fun updateBackStackSubtitle(controller: NavController) {
        try {
            val entries = controller.currentBackStack.value
            val labels = entries
                .mapNotNull { it.destination.label?.toString() }
                .filter { it.isNotBlank() && it != "nav_graph" }

            val subtitle = if (labels.isEmpty()) {
                "Stack: (empty)"
            } else {
                "Stack: [${labels.joinToString(" | ")}]"
            }
            supportActionBar?.subtitle = subtitle
            Log.d("NavDemo", subtitle)
        } catch (e: Exception) {
            supportActionBar?.subtitle = "Stack: (see Logcat)"
            Log.w("NavDemo", "Could not read backStack: ${e.message}")
        }
    }
}

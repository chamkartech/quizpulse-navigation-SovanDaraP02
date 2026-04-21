package com.example.android.androidtrivia

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.navigation.findNavController
import androidx.navigation.ui.NavigationUI
import com.example.android.androidtrivia.databinding.ActivityMainBinding

/**
 * MainActivity.kt
 *
 * Exercise 05 — Navigation Component: ActionBar & Up Button
 *
 * This activity hosts a single NavHostFragment and wires the ActionBar
 * to the Navigation Component so that:
 *   1. The ActionBar title automatically reflects the current destination.
 *   2. The Up button (←) appears on all non-start destinations.
 *   3. Pressing the Up button pops the back stack via NavController.
 */
class MainActivity : AppCompatActivity() {

    @Suppress("UNUSED_VARIABLE")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate the layout and set up Data Binding
        val binding = DataBindingUtil.setContentView<ActivityMainBinding>(
            this, R.layout.activity_main
        )

        // ── TODO 01 ────────────────────────────────────────────────────────────
        // Get the NavController from the NavHostFragment using the KTX extension.
        // The NavHostFragment's ID in activity_main.xml is: myNavHostFragment
        val navController = this.findNavController(R.id.myNavHostFragment)
        // ───────────────────────────────────────────────────────────────────────

        // ── TODO 02 ────────────────────────────────────────────────────────────
        // Link the ActionBar to the NavController via NavigationUI.
        // This single call makes the ActionBar:
        //   • Update its title to match the current destination's label
        //   • Show the Up (←) button on all non-start destinations
        NavigationUI.setupActionBarWithNavController(this, navController)
        // ───────────────────────────────────────────────────────────────────────
    }

    // ── TODO 03 ────────────────────────────────────────────────────────────────
    // Override onSupportNavigateUp() so the ActionBar Up button actually works.
    // Without this, pressing ← does nothing. This delegates Up navigation to
    // the NavController, which pops the back stack to the correct destination.
    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.myNavHostFragment)
        return navController.navigateUp()
    }
    // ───────────────────────────────────────────────────────────────────────────
}

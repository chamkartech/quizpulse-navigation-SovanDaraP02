package com.example.androidtrivia

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.core.view.MenuProvider
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.NavigationUI
import com.example.androidtrivia.databinding.FragmentTitleBinding

/**
 * TitleFragment — Exercise 06: Navigation + Overflow Menu
 *
 * This fragment demonstrates the MODERN MenuProvider API (Fragment 1.4.0+).
 *
 * ── PHASE 1 (Deprecated — DO NOT use in new code) ──────────────────────────
 *   override fun onCreateView(...): View? {
 *       setHasOptionsMenu(true)       // ❌ Deprecated
 *       return binding.root
 *   }
 *   override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) { // ❌ Deprecated
 *       super.onCreateOptionsMenu(menu, inflater)
 *       inflater.inflate(R.menu.overflow_menu, menu)
 *   }
 *   override fun onOptionsItemSelected(item: MenuItem): Boolean {           // ❌ Deprecated
 *       return NavigationUI.onNavDestinationSelected(item, view!!.findNavController())
 *               || super.onOptionsItemSelected(item)
 *   }
 *
 * ── PHASE 2 (Modern — implemented below) ───────────────────────────────────
 *   requireActivity().addMenuProvider(object : MenuProvider { ... },
 *       viewLifecycleOwner, Lifecycle.State.RESUMED)
 *
 *   Benefits:
 *   • Lifecycle-aware — menu auto-removed when view is destroyed (no leaks)
 *   • One call replaces 3 separate overrides
 *   • Tied to viewLifecycleOwner, not the Fragment itself
 */
class TitleFragment : Fragment() {

    private var _binding: FragmentTitleBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTitleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Navigate to game screen when Play button is tapped
        binding.playButton.setOnClickListener {
            findNavController().navigate(R.id.action_titleFragment_to_gameFragment)
        }

        // ── PHASE 2: Modern MenuProvider API ──────────────────────────────────
        // requireActivity() → we need the Activity because it owns the ActionBar
        // object : MenuProvider → anonymous class implementing the MenuProvider interface
        // viewLifecycleOwner → menu is AUTOMATICALLY removed when the Fragment view is destroyed
        // Lifecycle.State.RESUMED → menu is only active when the fragment is fully resumed
        requireActivity().addMenuProvider(object : MenuProvider {

            // Replaces: override fun onCreateOptionsMenu(menu, inflater)
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.overflow_menu, menu)
            }

            // Replaces: override fun onOptionsItemSelected(item)
            // Note: parameter is now 'menuItem', not 'item'
            // Note: findNavController() works directly here (no need for view!!)
            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                // NavigationUI matches menuItem.itemId with destination ids in nav_graph
                // If the id matches a destination → navigate there → return true
                // If no match → return false → let the || handle the Up button
                return NavigationUI.onNavDestinationSelected(menuItem, findNavController())
                        || (menuItem.itemId == android.R.id.home && findNavController().navigateUp())
            }

        }, viewLifecycleOwner, Lifecycle.State.RESUMED)
        // ──────────────────────────────────────────────────────────────────────
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null  // Prevent memory leaks
    }
}

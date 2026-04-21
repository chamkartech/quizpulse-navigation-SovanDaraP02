package com.example.d11navapp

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
import com.example.d11navapp.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    // View Binding — null outside onCreateView..onDestroyView
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Navigation buttons
        binding.btnGoToProfile.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_profile)
        }
        binding.btnGoToSearch.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_search)
        }
        binding.btnGoToSettings.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_settings)
        }

        // Overflow menu — Modern API (no deprecated setHasOptionsMenu)
        requireActivity().addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.overflow_menu, menu)
            }
            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                return when (menuItem.itemId) {
                    R.id.action_refresh -> {
                        (activity as? MainActivity)?.showToast("Refreshed!")
                        true
                    }
                    R.id.action_share -> {
                        (activity as? MainActivity)?.showToast("Share Home")
                        true
                    }
                    R.id.action_help -> {
                        (activity as? MainActivity)?.showToast("Help: Use the ☰ menu to navigate")
                        true
                    }
                    R.id.action_about -> {
                        (activity as? MainActivity)?.showToast("Day 11 — Navigation Exercise")
                        true
                    }
                    else -> false
                }
            }
        }, viewLifecycleOwner, Lifecycle.State.RESUMED)
    }

    // Always null the binding to avoid memory leaks
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

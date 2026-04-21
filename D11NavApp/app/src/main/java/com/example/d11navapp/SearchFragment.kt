package com.example.d11navapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import androidx.core.view.MenuProvider
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import com.example.d11navapp.databinding.FragmentSearchBinding

class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Search button click
        binding.btnSearch.setOnClickListener {
            performSearch()
        }

        // Keyboard "Search" action
        binding.searchEditText.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                performSearch()
                true
            } else {
                false
            }
        }

        // Overflow menu
        requireActivity().addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.overflow_menu, menu)
            }
            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                return when (menuItem.itemId) {
                    R.id.action_refresh -> {
                        binding.searchEditText.text?.clear()
                        binding.resultCard.visibility = View.GONE
                        binding.tvResultPlaceholder.visibility = View.VISIBLE
                        (activity as? MainActivity)?.showToast("Search cleared")
                        true
                    }
                    R.id.action_share -> {
                        val query = binding.searchEditText.text.toString()
                        if (query.isNotBlank()) {
                            (activity as? MainActivity)?.showToast("Sharing search: $query")
                        } else {
                            (activity as? MainActivity)?.showToast("Nothing to share yet")
                        }
                        true
                    }
                    else -> false
                }
            }
        }, viewLifecycleOwner, Lifecycle.State.RESUMED)
    }

    private fun performSearch() {
        val query = binding.searchEditText.text.toString().trim()
        if (query.isNotBlank()) {
            binding.tvResultPlaceholder.visibility = View.GONE
            binding.resultCard.visibility = View.VISIBLE
            binding.tvSearchResult.text = "Showing results for: \"$query\"\n\n" +
                "• Result 1 for $query\n" +
                "• Result 2 for $query\n" +
                "• Result 3 for $query"
        } else {
            (activity as? MainActivity)?.showToast("Please enter a search term")
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

package com.example.android.androidtrivia

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import com.example.android.androidtrivia.databinding.FragmentAboutBinding

/**
 * AboutFragment — reachable from the overflow menu on TitleFragment.
 *
 * The Up button (←) will appear here and navigate back to TitleFragment
 * via MainActivity.onSupportNavigateUp() → navController.navigateUp().
 */
class AboutFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = DataBindingUtil.inflate<FragmentAboutBinding>(
            inflater, R.layout.fragment_about, container, false
        )
        return binding.root
    }
}

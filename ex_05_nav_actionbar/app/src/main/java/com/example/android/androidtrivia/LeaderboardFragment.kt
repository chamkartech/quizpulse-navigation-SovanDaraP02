package com.example.android.androidtrivia

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import com.example.android.androidtrivia.databinding.FragmentLeaderboardBinding

/**
 * LeaderboardFragment — displays the top scores.
 *
 * This is a "leaf" screen — no navigation buttons here.
 * The Up button (←) in the ActionBar is the only way to go back,
 * which works because MainActivity overrides onSupportNavigateUp().
 */
class LeaderboardFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = DataBindingUtil.inflate<FragmentLeaderboardBinding>(
            inflater, R.layout.fragment_leaderboard, container, false
        )
        return binding.root
    }
}

package com.example.android.androidtrivia

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.android.androidtrivia.databinding.FragmentGameWonBinding

/**
 * GameWonFragment — shown when the player answers all questions correctly.
 *
 * The Up button (←) is visible here. Pressing it navigates back through the
 * stack via onSupportNavigateUp() → navController.navigateUp() in MainActivity.
 *
 * Navigation:
 *  - Play Again      → GameFragment (pops to title, starts fresh)
 *  - Leaderboard     → LeaderboardFragment
 *  - Up button (←)   → GameFragment (via back stack)
 */
class GameWonFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = DataBindingUtil.inflate<FragmentGameWonBinding>(
            inflater, R.layout.fragment_game_won, container, false
        )

        binding.tryAgainButton.setOnClickListener {
            findNavController().navigate(R.id.action_gameWonFragment_to_gameFragment)
        }

        binding.leaderboardButton.setOnClickListener {
            findNavController().navigate(R.id.action_gameWonFragment_to_leaderboardFragment)
        }

        return binding.root
    }
}

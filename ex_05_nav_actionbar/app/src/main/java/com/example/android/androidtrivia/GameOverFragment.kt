package com.example.android.androidtrivia

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.android.androidtrivia.databinding.FragmentGameOverBinding

/**
 * GameOverFragment — shown when the player selects a wrong answer.
 *
 * Navigation:
 *  - Try Again    → GameFragment (pops back to title first, then starts game)
 *  - Up button    → GameFragment (via back stack / navigateUp)
 */
class GameOverFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = DataBindingUtil.inflate<FragmentGameOverBinding>(
            inflater, R.layout.fragment_game_over, container, false
        )

        binding.tryAgainButton.setOnClickListener {
            findNavController().navigate(R.id.action_gameOverFragment_to_gameFragment)
        }

        return binding.root
    }
}

package com.example.navbackstack.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.navbackstack.R
import com.example.navbackstack.databinding.FragmentGameOverBinding
import com.example.navbackstack.viewmodel.GameViewModel

/**
 * GameOverFragment — Shown when the player runs out of lives.
 *
 * KEY LESSON: "Try Again" uses popUpTo="titleFragment" inclusive=false
 * This keeps Title at the bottom and removes everything above it,
 * then pushes a FRESH GameFragment. Stack stays clean on every replay.
 *
 * nav_graph action:
 *   <action
 *       android:id="@+id/action_gameOver_to_game"
 *       app:destination="@id/gameFragment"
 *       app:popUpTo="@id/titleFragment"
 *       app:popUpToInclusive="false"/>
 */
class GameOverFragment : Fragment() {

    private var _binding: FragmentGameOverBinding? = null
    private val binding get() = _binding!!

    private val viewModel: GameViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGameOverBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val score = viewModel.score.value ?: 0
        val total = viewModel.totalQuestions
        binding.tvScore.text = "You scored $score / $total"

        binding.btnTryAgain.setOnClickListener {
            // Reset state BEFORE navigating so GameFragment starts fresh
            viewModel.reset()
            // ✅ popUpTo="titleFragment" inclusive=false → Title stays, clean slate
            findNavController().navigate(R.id.action_gameOver_to_game)
        }

        binding.btnBackToTitle.setOnClickListener {
            // System navigates back to TitleFragment (it's the only thing below)
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

package com.example.navbackstack.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.navbackstack.R
import com.example.navbackstack.databinding.FragmentGameWonBinding
import com.example.navbackstack.viewmodel.GameViewModel

/**
 * GameWonFragment — Shown when the player completes all questions.
 *
 * KEY LESSON: Same pattern as GameOverFragment for "Play Again":
 * popUpTo="titleFragment" inclusive=false keeps the stack clean.
 *
 * nav_graph action:
 *   <action
 *       android:id="@+id/action_gameWon_to_game"
 *       app:destination="@id/gameFragment"
 *       app:popUpTo="@id/titleFragment"
 *       app:popUpToInclusive="false"/>
 */
class GameWonFragment : Fragment() {

    private var _binding: FragmentGameWonBinding? = null
    private val binding get() = _binding!!

    private val viewModel: GameViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGameWonBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val score = viewModel.score.value ?: 0
        val total = viewModel.totalQuestions
        binding.tvScore.text = "You scored $score / $total"
        binding.tvPerfect.visibility =
            if (score == total) View.VISIBLE else View.GONE

        binding.btnPlayAgain.setOnClickListener {
            viewModel.reset()
            // ✅ popUpTo="titleFragment" inclusive=false → stack: [Title, Game]
            findNavController().navigate(R.id.action_gameWon_to_game)
        }

        binding.btnBackToTitle.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

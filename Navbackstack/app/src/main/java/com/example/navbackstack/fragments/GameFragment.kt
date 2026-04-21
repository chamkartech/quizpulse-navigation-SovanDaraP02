package com.example.navbackstack.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.navbackstack.R
import com.example.navbackstack.databinding.FragmentGameBinding
import com.example.navbackstack.viewmodel.GameViewModel

/**
 * GameFragment — The active quiz screen.
 *
 * KEY LESSON: Both outgoing actions use popUpTo + popUpToInclusive="true"
 * so GameFragment is REMOVED from the back stack before the result screen
 * is pushed. This prevents the user going "Back" into a finished game.
 *
 * nav_graph actions:
 *   <action
 *       android:id="@+id/action_game_to_gameOver"
 *       app:destination="@id/gameOverFragment"
 *       app:popUpTo="@id/gameFragment"
 *       app:popUpToInclusive="true"/>
 *
 *   <action
 *       android:id="@+id/action_game_to_gameWon"
 *       app:destination="@id/gameWonFragment"
 *       app:popUpTo="@id/gameFragment"
 *       app:popUpToInclusive="true"/>
 */
class GameFragment : Fragment() {

    private var _binding: FragmentGameBinding? = null
    private val binding get() = _binding!!

    private val viewModel: GameViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGameBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        renderQuestion()
        setupObservers()
    }

    private fun renderQuestion() {
        val q = viewModel.currentQuestion
        val idx = viewModel.currentQuestionIndex.value ?: 0

        binding.tvQuestion.text = q.text
        binding.tvQuestionNumber.text =
            "Question ${idx + 1} / ${viewModel.totalQuestions}"

        val optionButtons = listOf(
            binding.btnOption0,
            binding.btnOption1,
            binding.btnOption2,
            binding.btnOption3
        )

        optionButtons.forEachIndexed { i, btn ->
            btn.text = q.options[i]
            btn.isEnabled = true
            resetButtonStyle(btn)
            btn.setOnClickListener { onAnswerSelected(i, optionButtons) }
        }

        binding.btnNext.visibility = View.GONE
        updateLivesDisplay()
        updateScoreDisplay()
    }

    private fun onAnswerSelected(index: Int, buttons: List<Button>) {
        viewModel.selectAnswer(index)

        val q = viewModel.currentQuestion
        buttons.forEachIndexed { i, btn ->
            btn.isEnabled = false
            when {
                i == q.correctIndex -> {
                    btn.setBackgroundColor(
                        ContextCompat.getColor(requireContext(), R.color.green_correct)
                    )
                    btn.setTextColor(
                        ContextCompat.getColor(requireContext(), R.color.white)
                    )
                }
                i == index && index != q.correctIndex -> {
                    btn.setBackgroundColor(
                        ContextCompat.getColor(requireContext(), R.color.red_wrong)
                    )
                    btn.setTextColor(
                        ContextCompat.getColor(requireContext(), R.color.white)
                    )
                }
            }
        }

        updateLivesDisplay()

        when {
            viewModel.isGameOver() -> {
                binding.btnNext.text = "See Results"
                binding.btnNext.visibility = View.VISIBLE
                binding.btnNext.setOnClickListener {
                    // ✅ popUpTo="gameFragment" inclusive="true" → removes GameFragment
                    findNavController().navigate(R.id.action_game_to_gameOver)
                }
            }
            viewModel.isGameWon() -> {
                binding.btnNext.text = "See Results"
                binding.btnNext.visibility = View.VISIBLE
                binding.btnNext.setOnClickListener {
                    // ✅ popUpTo="gameFragment" inclusive="true" → removes GameFragment
                    findNavController().navigate(R.id.action_game_to_gameWon)
                }
            }
            viewModel.hasMoreQuestions() -> {
                binding.btnNext.text = "Next Question →"
                binding.btnNext.visibility = View.VISIBLE
                binding.btnNext.setOnClickListener {
                    viewModel.nextQuestion()
                    renderQuestion()
                }
            }
            else -> {
                // Last question answered correctly & no more questions = win
                binding.btnNext.text = "See Results"
                binding.btnNext.visibility = View.VISIBLE
                binding.btnNext.setOnClickListener {
                    findNavController().navigate(R.id.action_game_to_gameWon)
                }
            }
        }
    }

    private fun setupObservers() {
        viewModel.lives.observe(viewLifecycleOwner) { updateLivesDisplay() }
        viewModel.score.observe(viewLifecycleOwner) { updateScoreDisplay() }
    }

    private fun updateLivesDisplay() {
        val lives = viewModel.lives.value ?: 3
        binding.tvLives.text = "❤️".repeat(lives.coerceAtLeast(0)) +
                "🖤".repeat((3 - lives).coerceAtLeast(0))
    }

    private fun updateScoreDisplay() {
        binding.tvScore.text = "Score: ${viewModel.score.value ?: 0}"
    }

    private fun resetButtonStyle(btn: Button) {
        btn.setBackgroundColor(
            ContextCompat.getColor(requireContext(), R.color.option_default_bg)
        )
        btn.setTextColor(
            ContextCompat.getColor(requireContext(), R.color.option_default_text)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

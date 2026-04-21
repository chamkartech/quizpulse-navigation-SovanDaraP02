package com.example.trivia

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.trivia.databinding.FragmentGameBinding

class GameFragment : Fragment() {

    private var _binding: FragmentGameBinding? = null
    private val binding get() = _binding!!

    // ── Questions bank: index 0 of answers list = correct answer ──
    private val questions = mutableListOf(
        Question(
            text = "Which class exposes LiveData to the UI layer?",
            answers = listOf("ViewModel", "Fragment", "Activity", "Repository")
        ),
        Question(
            text = "What annotation marks a Composable function?",
            answers = listOf("@Composable", "@Preview", "@Component", "@Inject")
        ),
        Question(
            text = "Safe Args generates type-safe navigation code at which phase?",
            answers = listOf("Compile time", "Runtime", "Debug only", "Test time")
        ),
        Question(
            text = "Which NavGraph argType represents a whole number?",
            answers = listOf("integer", "Int", "Number", "long")
        ),
        Question(
            text = "Which Kotlin delegate retrieves Safe Args in a Fragment?",
            answers = listOf("by navArgs()", "by lazy", "by viewModels()", "by activityViewModels()")
        )
    )

    private var currentIndex = 0
    private var numCorrect   = 0
    private var shuffledAnswers = listOf<String>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGameBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Shuffle question order every game
        questions.shuffle()

        loadQuestion()

        binding.btnSubmit.setOnClickListener { onSubmit() }
    }

    private fun loadQuestion() {
        val q = questions[currentIndex]

        // Shuffle answers so correct one isn't always first in UI
        shuffledAnswers = q.answers.shuffled()

        val total = questions.size

        binding.tvQuestionLabel.text  = "Question ${currentIndex + 1} / $total"
        binding.tvScore.text          = "Score: $numCorrect"
        binding.tvQuestion.text       = q.text
        binding.progressBar.progress  = ((currentIndex + 1) * 100) / total
        binding.rgAnswers.clearCheck()

        binding.rbOptionA.text = shuffledAnswers[0]
        binding.rbOptionB.text = shuffledAnswers[1]
        binding.rbOptionC.text = shuffledAnswers[2]
        binding.rbOptionD.text = shuffledAnswers[3]
    }

    private fun onSubmit() {
        val selectedId = binding.rgAnswers.checkedRadioButtonId

        // Guard: nothing selected
        if (selectedId == -1) {
            Toast.makeText(requireContext(), "Please select an answer!", Toast.LENGTH_SHORT).show()
            return
        }

        // Map selected radio → answer text
        val selectedText = when (selectedId) {
            R.id.rb_option_a -> binding.rbOptionA.text.toString()
            R.id.rb_option_b -> binding.rbOptionB.text.toString()
            R.id.rb_option_c -> binding.rbOptionC.text.toString()
            else             -> binding.rbOptionD.text.toString()
        }

        val correctAnswer = questions[currentIndex].answers[0]

        if (selectedText == correctAnswer) {
            numCorrect++
            Toast.makeText(requireContext(), "✅ Correct!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(
                requireContext(),
                "❌ Wrong! Answer: $correctAnswer",
                Toast.LENGTH_SHORT
            ).show()
        }

        currentIndex++

        if (currentIndex < questions.size) {
            // More questions remain
            loadQuestion()
        } else {
            // ── PHASE 3: Send args using GameFragmentDirections ──
            // Before Safe Args (OLD — risky, typos compile silently):
            //   val bundle = Bundle()
            //   bundle.putInt("numQuestions", questions.size)
            //   bundle.putInt("numCorrect", numCorrect)
            //   findNavController().navigate(R.id.action_gameFragment_to_gameWonFragment, bundle)
            //
            // After Safe Args (NEW — type-safe, compile-time checked):
            val action = GameFragmentDirections
                .actionGameFragmentToGameWonFragment(
                    numQuestions = questions.size,
                    numCorrect   = numCorrect
                )
            findNavController().navigate(action)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

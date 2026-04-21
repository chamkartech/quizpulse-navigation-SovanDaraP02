package com.example.androidtrivia

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.androidtrivia.databinding.FragmentGameBinding

data class Question(
    val text: String,
    val answers: List<String>,   // index 0 is always the correct answer (shuffled on display)
    val correctAnswer: String = answers[0]
)

class GameFragment : Fragment() {

    private var _binding: FragmentGameBinding? = null
    private val binding get() = _binding!!

    private val questions = mutableListOf(
        Question(
            "What does addMenuProvider() replace in the modern API?",
            listOf("setHasOptionsMenu()", "setContentView()", "onStart()", "inflateMenu()")
        ),
        Question(
            "Which lifecycle owner makes the menu auto-remove when the view is destroyed?",
            listOf("viewLifecycleOwner", "this", "activity", "lifecycleOwner")
        ),
        Question(
            "Which MenuProvider method replaces onCreateOptionsMenu()?",
            listOf("onCreateMenu()", "onOptionsItemSelected()", "inflateMenu()", "onPrepareMenu()")
        ),
        Question(
            "Which NavigationUI method matches menu item IDs to nav destinations?",
            listOf("onNavDestinationSelected()", "navigate()", "findNavController()", "setupWithNavController()")
        ),
        Question(
            "In MenuProvider, what is the correct parameter name for the inflater?",
            listOf("menuInflater", "inflater", "layoutInflater", "menuBuilder")
        )
    )

    private var currentQuestion: Question? = null
    private var shuffledAnswers: List<String> = emptyList()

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

        questions.shuffle()
        loadQuestion()

        binding.submitButton.setOnClickListener { onSubmitAnswer() }
    }

    private fun loadQuestion() {
        currentQuestion = questions.random()
        shuffledAnswers = currentQuestion!!.answers.shuffled()

        binding.questionText.text = currentQuestion!!.text

        val radioButtons = listOf(
            binding.radioButton0,
            binding.radioButton1,
            binding.radioButton2,
            binding.radioButton3
        )
        radioButtons.forEachIndexed { i, rb ->
            rb.text = shuffledAnswers[i]
            rb.isChecked = false
        }
        binding.radioGroup.clearCheck()
    }

    private fun onSubmitAnswer() {
        val selectedId = binding.radioGroup.checkedRadioButtonId
        if (selectedId == -1) {
            Toast.makeText(requireContext(), "Please select an answer!", Toast.LENGTH_SHORT).show()
            return
        }

        val selectedIndex = when (selectedId) {
            R.id.radioButton0 -> 0
            R.id.radioButton1 -> 1
            R.id.radioButton2 -> 2
            R.id.radioButton3 -> 3
            else -> return
        }

        val selectedAnswer = shuffledAnswers[selectedIndex]
        val isCorrect = selectedAnswer == currentQuestion!!.correctAnswer

        if (isCorrect) {
            findNavController().navigate(R.id.action_gameFragment_to_gameWonFragment)
        } else {
            findNavController().navigate(R.id.action_gameFragment_to_gameOverFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

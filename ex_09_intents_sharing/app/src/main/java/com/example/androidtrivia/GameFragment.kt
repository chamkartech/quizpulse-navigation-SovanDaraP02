package com.example.androidtrivia

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.androidtrivia.databinding.FragmentGameBinding

class GameFragment : Fragment() {

    private var _binding: FragmentGameBinding? = null
    private val binding get() = _binding!!

    // All 5 trivia questions. answers[0] is always the correct answer.
    private val questions: MutableList<Question> = mutableListOf(
        Question(
            text = "What is the entry point of an Android app?",
            answers = listOf("Activity", "Service", "Fragment", "BroadcastReceiver")
        ),
        Question(
            text = "Which language is officially recommended for Android development?",
            answers = listOf("Kotlin", "Java", "Python", "C++")
        ),
        Question(
            text = "What does XML stand for in Android layouts?",
            answers = listOf(
                "Extensible Markup Language",
                "Extra Markup Language",
                "External Module Layout",
                "Executable Memory Language"
            )
        ),
        Question(
            text = "What is a Fragment in Android?",
            answers = listOf(
                "A portion of user interface in an Activity",
                "A full-screen window",
                "A background service",
                "A database helper"
            )
        ),
        Question(
            text = "What component is used for background work in Android?",
            answers = listOf("WorkManager", "Activity", "Fragment", "ContentProvider")
        )
    ).also { it.shuffle() }

    private var questionIndex = 0
    private val numQuestions = questions.size
    private var numCorrect = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGameBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.questionProgress.max = numQuestions
        displayQuestion()
        binding.submitButton.setOnClickListener { onSubmit() }
    }

    private fun displayQuestion() {
        val q = questions[questionIndex]
        binding.questionNumberText.text = "Question ${questionIndex + 1} / $numQuestions"
        binding.questionProgress.progress = questionIndex
        binding.questionText.text = q.text

        // Shuffle the display order; remember which text is correct via the RadioGroup tag
        val shuffled = q.answers.toMutableList().also { it.shuffle() }
        binding.firstAnswerRadioButton.text  = shuffled[0]
        binding.secondAnswerRadioButton.text = shuffled[1]
        binding.thirdAnswerRadioButton.text  = shuffled[2]
        binding.fourthAnswerRadioButton.text = shuffled[3]

        // Store correct answer text so we can compare without tracking index
        binding.answerGroup.tag = q.answers[q.correctAnswerIndex]
        binding.answerGroup.clearCheck()
    }

    private fun onSubmit() {
        val checkedId = binding.answerGroup.checkedRadioButtonId
        if (checkedId == -1) {
            Toast.makeText(requireContext(), "Please select an answer!", Toast.LENGTH_SHORT).show()
            return
        }

        val selected = when (checkedId) {
            R.id.firstAnswerRadioButton  -> binding.firstAnswerRadioButton.text.toString()
            R.id.secondAnswerRadioButton -> binding.secondAnswerRadioButton.text.toString()
            R.id.thirdAnswerRadioButton  -> binding.thirdAnswerRadioButton.text.toString()
            R.id.fourthAnswerRadioButton -> binding.fourthAnswerRadioButton.text.toString()
            else -> ""
        }
        val correct = binding.answerGroup.tag as String
        val isCorrect = selected == correct

        if (isCorrect) {
            numCorrect++
            Toast.makeText(requireContext(), "✅ Correct!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(
                requireContext(), "❌ Wrong! Answer: $correct", Toast.LENGTH_SHORT
            ).show()
            // Wrong answer → Game Over
            findNavController().navigate(R.id.action_gameFragment_to_gameOverFragment)
            return
        }

        questionIndex++
        if (questionIndex < numQuestions) {
            displayQuestion()
        } else {
            // All questions answered correctly → You Won!
            findNavController().navigate(
                GameFragmentDirections.actionGameFragmentToGameWonFragment(
                    numCorrect = numCorrect,
                    numQuestions = numQuestions
                )
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

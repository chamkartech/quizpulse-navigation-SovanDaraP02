package com.example.android.navigation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import com.example.android.navigation.databinding.FragmentGameBinding

data class Question(val text: String, val answers: List<String>)

val questions = mutableListOf(
    Question(
        text = "What is the primary UI unit in Android Jetpack Navigation?",
        answers = listOf("Fragment", "Activity", "View", "Dialog")
    ),
    Question(
        text = "Which class manages navigation between fragments in Jetpack Navigation?",
        answers = listOf("NavController", "FragmentManager", "Intent", "BackStack")
    ),
    Question(
        text = "What component hosts the NavController in your layout XML?",
        answers = listOf("NavHostFragment", "NavGraphFragment", "FragmentContainerView", "FrameLayout")
    ),
    Question(
        text = "Which file defines the navigation graph in Android Studio?",
        answers = listOf("nav_graph.xml", "navigation.xml", "graph.xml", "routes.xml")
    ),
    Question(
        text = "Which class provides the hamburger icon for a Navigation Drawer?",
        answers = listOf("DrawerLayout", "NavigationView", "ActionBar", "Toolbar")
    )
)

class GameFragment : Fragment() {

    private lateinit var binding: FragmentGameBinding

    private val shuffledQuestions = questions.shuffled().toMutableList()
    private var currentIndex = 0
    private var score = 0

    private lateinit var currentQuestion: Question
    private lateinit var answers: MutableList<String>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_game, container, false)

        loadQuestion()

        binding.submitButton.setOnClickListener {
            val checkedId = binding.questionRadioGroup.checkedRadioButtonId
            if (checkedId == -1) {
                Toast.makeText(context, "Please select an answer", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val answerId = binding.questionRadioGroup.indexOfChild(
                binding.questionRadioGroup.findViewById(checkedId)
            )
            val userAnswer = answers[answerId]

            if (userAnswer == currentQuestion.answers[0]) {
                score++
                currentIndex++
                if (currentIndex < shuffledQuestions.size) {
                    loadQuestion()
                } else {
                    // All questions answered correctly
                    it.findNavController().navigate(R.id.action_gameFragment_to_gameWonFragment)
                }
            } else {
                it.findNavController().navigate(R.id.action_gameFragment_to_gameOverFragment)
            }
        }

        return binding.root
    }

    private fun loadQuestion() {
        currentQuestion = shuffledQuestions[currentIndex]
        answers = currentQuestion.answers.toMutableList()
        answers.shuffle()

        binding.questionText.text = currentQuestion.text
        binding.questionRadioGroup.clearCheck()

        binding.firstAnswerRadioButton.text = answers[0]
        binding.secondAnswerRadioButton.text = answers[1]
        binding.thirdAnswerRadioButton.text = answers[2]
        binding.fourthAnswerRadioButton.text = answers[3]

        binding.questionCountText.text = getString(
            R.string.question_count, currentIndex + 1, shuffledQuestions.size
        )
    }
}

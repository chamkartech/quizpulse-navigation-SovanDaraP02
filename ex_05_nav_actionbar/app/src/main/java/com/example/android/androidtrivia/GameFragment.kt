package com.example.android.androidtrivia

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.android.androidtrivia.databinding.FragmentGameBinding

/** Simple data class representing one trivia question. */
data class Question(
    val text: String,
    val answers: List<String>  // answers[0] is always the CORRECT answer
)

/**
 * GameFragment — displays trivia questions one at a time.
 *
 * The Up button (←) is visible here because this is NOT the start destination.
 * NavigationUI.setupActionBarWithNavController() in MainActivity handles this automatically.
 *
 * Navigation:
 *  - All correct → GameWonFragment
 *  - Wrong answer → GameOverFragment
 *  - Up button   → back to TitleFragment (via navigateUp)
 */
class GameFragment : Fragment() {

    // --- Question bank (correct answer is always index 0) ---
    private val questions = mutableListOf(
        Question(
            text = "What is Android Jetpack?",
            answers = listOf(
                "A set of libraries, tools and architectural guidance",
                "A rocket booster for phones",
                "A new programming language by Google",
                "A UI design framework only"
            )
        ),
        Question(
            text = "Which class manages app navigation in Jetpack Navigation?",
            answers = listOf(
                "NavController",
                "FragmentManager",
                "ActivityManager",
                "NavigationHandler"
            )
        ),
        Question(
            text = "What does NavigationUI.setupActionBarWithNavController() do?",
            answers = listOf(
                "Links the ActionBar title and Up button to the NavController",
                "Creates a new ActionBar from scratch",
                "Disables the system Back button",
                "Adds a BottomNavigationView automatically"
            )
        ),
        Question(
            text = "Which method must you override to make the Up button work?",
            answers = listOf(
                "onSupportNavigateUp()",
                "onBackPressed()",
                "onUpPressed()",
                "navigateBack()"
            )
        ),
        Question(
            text = "What does navController.navigateUp() return?",
            answers = listOf(
                "Boolean — true if navigation happened, false otherwise",
                "Unit — it returns nothing",
                "Int — the destination ID",
                "Fragment — the previous fragment"
            )
        )
    )

    private lateinit var currentQuestion: Question
    private lateinit var answers: MutableList<String>
    private var questionIndex = 0
    private val numQuestions = minOf(questions.size, 3)  // ask 3 questions per game

    private lateinit var binding: FragmentGameBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = DataBindingUtil.inflate(
            inflater, R.layout.fragment_game, container, false
        )

        randomizeQuestions()
        binding.gameFragment = this
        binding.submitButton.setOnClickListener { onSubmit() }

        return binding.root
    }

    private fun randomizeQuestions() {
        questions.shuffle()
        questionIndex = 0
        setQuestion()
    }

    private fun setQuestion() {
        currentQuestion = questions[questionIndex]
        answers = currentQuestion.answers.toMutableList()
        answers.shuffle()

        binding.apply {
            questionText.text = currentQuestion.text
            questionCountText.text = getString(R.string.question_of, questionIndex + 1, numQuestions)
            answer1.text = answers[0]
            answer2.text = answers[1]
            answer3.text = answers[2]
            answer4.text = answers[3]
            answerGroup.clearCheck()
        }
    }

    private fun onSubmit() {
        val checkedId = binding.answerGroup.checkedRadioButtonId

        if (checkedId == -1) {
            Toast.makeText(requireContext(), "Please select an answer!", Toast.LENGTH_SHORT).show()
            return
        }

        val selectedAnswer = when (checkedId) {
            R.id.answer1 -> binding.answer1.text.toString()
            R.id.answer2 -> binding.answer2.text.toString()
            R.id.answer3 -> binding.answer3.text.toString()
            else         -> binding.answer4.text.toString()
        }

        if (selectedAnswer == currentQuestion.answers[0]) {
            // Correct!
            questionIndex++
            if (questionIndex < numQuestions) {
                setQuestion()
            } else {
                // All questions answered correctly → Game Won
                findNavController().navigate(R.id.action_gameFragment_to_gameWonFragment)
            }
        } else {
            // Wrong answer → Game Over
            findNavController().navigate(R.id.action_gameFragment_to_gameOverFragment)
        }
    }
}

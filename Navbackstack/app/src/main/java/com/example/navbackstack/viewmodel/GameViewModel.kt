package com.example.navbackstack.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

/**
 * Shared ViewModel that holds the game state across all fragments.
 * Scoped to the Activity so all fragments share the same instance.
 */
class GameViewModel : ViewModel() {

    data class Question(
        val text: String,
        val options: List<String>,
        val correctIndex: Int
    )

    private val allQuestions = listOf(
        Question(
            "What does 'popUpTo' do in Android Navigation?",
            listOf(
                "Adds a fragment to the back stack",
                "Removes destinations from the back stack before navigating",
                "Creates a pop-up dialog",
                "Animates the fragment transition"
            ),
            correctIndex = 1
        ),
        Question(
            "When 'popUpToInclusive=true', the destination specified in popUpTo is…",
            listOf(
                "Kept in the back stack",
                "Duplicated",
                "Also removed from the back stack",
                "Moved to the top"
            ),
            correctIndex = 2
        ),
        Question(
            "Which component hosts the NavController in an Activity?",
            listOf(
                "FragmentManager",
                "NavHostFragment",
                "NavGraph",
                "BackStackEntry"
            ),
            correctIndex = 1
        ),
        Question(
            "What happens to GameFragment after 'popUpTo gameFragment inclusive=true' when navigating to GameOver?",
            listOf(
                "It stays at the bottom of the stack",
                "It is duplicated",
                "It is removed from the back stack",
                "It becomes the start destination"
            ),
            correctIndex = 2
        ),
        Question(
            "The start destination of a nav graph is…",
            listOf(
                "Always MainActivity",
                "Set by app:startDestination attribute",
                "The last fragment defined",
                "Determined at runtime only"
            ),
            correctIndex = 1
        )
    )

    private val _currentQuestionIndex = MutableLiveData(0)
    val currentQuestionIndex: LiveData<Int> = _currentQuestionIndex

    private val _score = MutableLiveData(0)
    val score: LiveData<Int> = _score

    private val _lives = MutableLiveData(3)
    val lives: LiveData<Int> = _lives

    private val _selectedAnswer = MutableLiveData<Int?>()
    val selectedAnswer: LiveData<Int?> = _selectedAnswer

    val currentQuestion: Question
        get() = allQuestions[_currentQuestionIndex.value ?: 0]

    val totalQuestions: Int
        get() = allQuestions.size

    fun selectAnswer(index: Int) {
        _selectedAnswer.value = index
        if (index == currentQuestion.correctIndex) {
            _score.value = (_score.value ?: 0) + 1
        } else {
            _lives.value = (_lives.value ?: 3) - 1
        }
    }

    fun nextQuestion() {
        _selectedAnswer.value = null
        _currentQuestionIndex.value = (_currentQuestionIndex.value ?: 0) + 1
    }

    fun isGameOver(): Boolean = (_lives.value ?: 3) <= 0

    fun isGameWon(): Boolean {
        if (isGameOver()) return false
        val idx = _currentQuestionIndex.value ?: 0
        // Won when we've answered the last question and still have lives
        return idx >= allQuestions.size - 1 && _selectedAnswer.value != null
    }

    fun hasMoreQuestions(): Boolean {
        val idx = _currentQuestionIndex.value ?: 0
        return idx < allQuestions.size - 1
    }

    fun reset() {
        _currentQuestionIndex.value = 0
        _score.value = 0
        _lives.value = 3
        _selectedAnswer.value = null
    }
}

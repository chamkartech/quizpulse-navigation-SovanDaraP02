package com.example.androidtrivia

/**
 * A single trivia question.
 * [answers][0] is always the correct answer; the UI shuffles display order.
 */
data class Question(
    val text: String,
    val answers: List<String>,
    val correctAnswerIndex: Int = 0
)

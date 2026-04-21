package com.example.trivia

data class Question(
    val text: String,
    val answers: List<String>  // index 0 = correct answer
)

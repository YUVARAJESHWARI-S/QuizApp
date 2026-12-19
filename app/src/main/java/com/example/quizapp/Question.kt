package com.example.quizapp

// Question Model: prompt, options and answer key
data class Question(
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int
)

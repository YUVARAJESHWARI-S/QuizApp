package com.example.quizapp

object QuestionBank {
    fun getQuestions(): List<Question> = listOf(
        Question(
            "Which language is officially preferred for Android development by Google?",
            listOf("Java", "Kotlin", "Python", "C#"), 1
        ),
        Question(
            "Which file declares activities and permissions of an Android app?",
            listOf("build.gradle", "strings.xml", "AndroidManifest.xml", "MainActivity.kt"), 2
        ),
        Question(
            "Which class is used to move from one screen (Activity) to another?",
            listOf("Intent", "Bundle", "Fragment", "Adapter"), 0
        ),
        Question(
            "Which keyword creates a Kotlin class mainly to hold data?",
            listOf("object", "sealed", "data class", "enum"), 2
        ),
        Question(
            "Which widget shows how far the user has progressed?",
            listOf("TextView", "ProgressBar", "ImageView", "Switch"), 1
        ),
        Question(
            "What does ECE stand for?",
            listOf(
                "Electronics and Communication Engineering",
                "Electrical and Computer Engineering",
                "Embedded and Circuit Engineering",
                "Electronics and Control Engineering"
            ), 0
        )
    )
}

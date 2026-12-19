package com.example.quizapp

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private val questions = QuestionBank.getQuestions()
    private var currentIndex = 0
    private var score = 0
    private var answered = false

    private lateinit var tvProgress: TextView
    private lateinit var tvQuestion: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var optionButtons: List<MaterialButton>
    private lateinit var btnNext: MaterialButton

    private val colorDefault = Color.parseColor("#37474F")
    private val colorCorrect = Color.parseColor("#2E7D32")
    private val colorWrong = Color.parseColor("#C62828")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvProgress = findViewById(R.id.tvProgress)
        tvQuestion = findViewById(R.id.tvQuestion)
        progressBar = findViewById(R.id.progressBar)
        btnNext = findViewById(R.id.btnNext)
        optionButtons = listOf(
            findViewById(R.id.btnOption1),
            findViewById(R.id.btnOption2),
            findViewById(R.id.btnOption3),
            findViewById(R.id.btnOption4)
        )

        progressBar.max = questions.size

        optionButtons.forEachIndexed { i, button ->
            button.setOnClickListener { onOptionSelected(i) }
        }
        btnNext.setOnClickListener { goToNext() }

        showQuestion()
    }

    private fun showQuestion() {
        val q = questions[currentIndex]
        answered = false

        tvProgress.text = "Question ${currentIndex + 1} of ${questions.size}"
        progressBar.progress = currentIndex + 1
        tvQuestion.text = q.prompt

        optionButtons.forEachIndexed { i, button ->
            button.text = q.options[i]
            button.isEnabled = true
            button.backgroundTintList = ColorStateList.valueOf(colorDefault)
        }

        btnNext.visibility = android.view.View.INVISIBLE
        btnNext.text = if (currentIndex == questions.size - 1) "Finish" else "Next"
    }

    private fun onOptionSelected(selected: Int) {
        if (answered) return
        answered = true

        val correct = questions[currentIndex].correctIndex
        if (selected == correct) {
            score++
            setColor(optionButtons[selected], colorCorrect)
        } else {
            setColor(optionButtons[selected], colorWrong)
            setColor(optionButtons[correct], colorCorrect)
        }
        btnNext.visibility = android.view.View.VISIBLE
    }

    private fun setColor(button: MaterialButton, color: Int) {
        button.backgroundTintList = ColorStateList.valueOf(color)
    }

    private fun goToNext() {
        currentIndex++
        if (currentIndex < questions.size) {
            showQuestion()
        } else {
            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra("SCORE", score)
                putExtra("TOTAL", questions.size)
            }
            startActivity(intent)
            finish()
        }
    }
}

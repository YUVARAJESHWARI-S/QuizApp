package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 0)
        val percent = if (total == 0) 0 else score * 100 / total

        findViewById<TextView>(R.id.tvScore).text = "$score / $total"
        findViewById<TextView>(R.id.tvPercent).text = "$percent%"
        findViewById<TextView>(R.id.tvMessage).text = when {
            percent == 100 -> "Perfect! Excellent work!"
            percent >= 70 -> "Great job!"
            percent >= 40 -> "Good try, keep practising!"
            else -> "Don't give up, try again!"
        }

        findViewById<MaterialButton>(R.id.btnRetry).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}

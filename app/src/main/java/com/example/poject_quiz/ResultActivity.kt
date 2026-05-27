package com.example.poject_quiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 10)

        findViewById<TextView>(R.id.tvScore).text = "$score / $total"
        findViewById<TextView>(R.id.tvMessage).text = when {
            score == total -> "godlike"
            score >= total * 0.7 -> "хорош!"
            score >= total * 0.4 -> "неплохо, но слабовато"
            else -> "попробуй ещё раз!"
        }

        findViewById<Button>(R.id.btnRestart).setOnClickListener {
            startActivity(Intent(this, QuizActivity::class.java))
            finish()
        }
    }
}
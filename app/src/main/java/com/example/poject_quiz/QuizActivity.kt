package com.example.poject_quiz

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    private val questions = QuizData.questions
    private var currentIndex = 0
    private var score = 0
    private lateinit var buttons: List<Button>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        buttons = listOf(
            findViewById(R.id.btn0),
            findViewById(R.id.btn1),
            findViewById(R.id.btn2),
            findViewById(R.id.btn3)
        )

        loadQuestion()
    }

    private fun loadQuestion() {
        val q = questions[currentIndex]
        findViewById<TextView>(R.id.tvQuestion).text = q.text
        findViewById<TextView>(R.id.tvProgress).text =
            "Вопрос ${currentIndex + 1}/${questions.size}"
        findViewById<ProgressBar>(R.id.progressBar).progress = currentIndex + 1

        buttons.forEachIndexed { i, btn ->
            btn.text = q.options[i]
            btn.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#16213E"))
            btn.isEnabled = true
            btn.setOnClickListener { onAnswerSelected(i) }
        }
    }

    private fun onAnswerSelected(selectedIndex: Int) {
        val correct = questions[currentIndex].correctIndex
        buttons.forEach { it.isEnabled = false }

        buttons[correct].backgroundTintList =
            ColorStateList.valueOf(Color.parseColor("#4CAF50"))
        if (selectedIndex != correct) {
            buttons[selectedIndex].backgroundTintList =
                ColorStateList.valueOf(Color.parseColor("#E94560"))
        } else {
            score++
        }

        Handler(Looper.getMainLooper()).postDelayed({
            currentIndex++
            if (currentIndex < questions.size) {
                loadQuestion()
            } else {
                goToResult()
            }
        }, 1000)
    }

    private fun goToResult() {
        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra("SCORE", score)
        intent.putExtra("TOTAL", questions.size)
        startActivity(intent)
        finish()
    }
}
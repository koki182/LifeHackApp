package com.example.lifehackapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class QuizActivity : AppCompatActivity() {
    var index = 0
    var score = 0

    lateinit var questionText: TextView
    lateinit var feedbackText: TextView

    val questions = arrayOf(
        "Studying all night (all-nighter) helps you perform better",
        "Study for 25 minutes, then take a 5-minute break.",
        "Reading notes over and over is enough",
        "Instead of just reading notes, quiz yourself constantly.",
        "You’re either smart or not.",
        "Using Past Papers",
        "Music always helps you study",
        "Study Hard Subjects First",
        "Highlighting everything helps you remember.",
        "Keep your phone away or on silent"
    )

    val answers = arrayOf(false, true, false, true, false,true, false, true, false, true)

    val explanations = arrayOf(
        "Myth: Lack of sleep actually makes you forget more and think slower.",
        "Hack: It keeps your brain fresh and prevents burnout.",
        "Myth: That’s passive learning. You need active recall and practice.",
        "Hack: Your brain learns better by retrieving information.",
        "Myth: Skills improve with practice. Intelligence grows with effort.",
        "Hack: Practicing old tests helps you understand question patterns and boosts confidence.",
        "Myth: Lyrics can distract you, especially when learning new content.",
        "Hack: Your brain is freshest earlier, so tackle the toughest subject first.",
        "Myth: Highlighting too much doesn’t help your brain prioritize.",
        "Hack: It reduces distractions and improves focus."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        questionText = findViewById(R.id.questionText)
        feedbackText = findViewById(R.id.feedbackText)

        val hackButton = findViewById<Button>(R.id.hackButton)
        val mythButton = findViewById<Button>(R.id.mythButton)
        val nextButton = findViewById<Button>(R.id.nextButton)

        loadQuestion()

        hackButton.setOnClickListener { checkAnswer(true) }
        mythButton.setOnClickListener { checkAnswer(false) }

        nextButton.setOnClickListener {
            index++
            if (index < questions.size) {
                loadQuestion()
                feedbackText.text = ""
            } else {
                val intent = Intent(this, ScoreActivity::class.java)
                intent.putExtra("score", score)
                intent.putExtra("total", questions.size)
                startActivity(intent)
                finish()
            }
        }
    }

    private fun loadQuestion() {
        questionText.text = questions[index]
    }

    private fun checkAnswer(userAnswer: Boolean) {
        if (userAnswer == answers[index]) {
            score++
            feedbackText.text = "Correct! ${explanations[index]}"
        } else {
            feedbackText.text = "Wrong! ${explanations[index]}"
        }
    }
}

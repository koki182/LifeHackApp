package com.example.lifehackapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ReviewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_review)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // The ID in activity_review.xml is questionsContainer, not reviewLayout
        val layout = findViewById<LinearLayout>(R.id.questionsContainer)
        val homeButton = findViewById<Button>(R.id.homeButton)


        homeButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        val questions = arrayOf(
            "Lack of sleep actually makes you forget more and think slower.",
            "It keeps your brain fresh and prevents burnout.",
            "That’s passive learning. You need active recall and practice.",
            "Your brain learns better by retrieving information.",
            "Skills improve with practice. Intelligence grows with effort.",
            "Practicing old tests helps you understand question patterns and boosts confidence.",
            "Lyrics can distract you, especially when learning new content.",
            "Your brain is freshest earlier, so tackle the toughest subject first.",
            "Highlighting too much doesn’t help your brain prioritize.",
            "It reduces distractions and improves focus."
        )

        val answers = arrayOf(false, true, false, true, false, true, false, true, false, true)

        // Dynamically add the review items to the layout
        for (i in questions.indices) {
            val tv = TextView(this)
            val answerText = if (answers[i]) "Hack" else "Myth"
            tv.text = "${i + 1}. ${questions[i]}\nAnswer: $answerText\n"
            tv.setPadding(0, 0, 0, 20)
            tv.setTextColor(android.graphics.Color.BLACK)
            // Using addView(tv) to append to the LinearLayout
            layout.addView(tv)
        }
    }
}

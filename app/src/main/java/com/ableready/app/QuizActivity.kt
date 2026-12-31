package com.ableready.app

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.ableready.app.databinding.ActivityQuizBinding

class QuizActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQuizBinding
    private val questions = QuizProvider.getQuestions()
    private var currentIndex = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        showQuestion()

        binding.btnQuizNext.setOnClickListener {
            val selectedId = binding.rgQuizOptions.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val selectedIndex = when (selectedId) {
                R.id.rbOption1 -> 0
                R.id.rbOption2 -> 1
                else -> 2
            }
            if (selectedIndex == questions[currentIndex].correctIndex) {
                score++
            }
            currentIndex++
            if (currentIndex < questions.size) {
                showQuestion()
            } else {
                showResult()
            }
        }

        binding.btnQuizRestart.setOnClickListener {
            currentIndex = 0
            score = 0
            binding.rgQuizOptions.visibility = View.VISIBLE
            binding.btnQuizNext.visibility = View.VISIBLE
            binding.btnQuizRestart.visibility = View.GONE
            showQuestion()
        }
    }

    private fun showQuestion() {
        val q = questions[currentIndex]
        binding.tvQuizProgress.text = "Question ${currentIndex + 1} of ${questions.size}"
        binding.tvQuizQuestion.text = q.question
        binding.rbOption1.text = q.options[0]
        binding.rbOption2.text = q.options[1]
        binding.rbOption3.text = q.options[2]
        binding.rgQuizOptions.clearCheck()
    }

    private fun showResult() {
        binding.tvQuizProgress.text = "Quiz Complete!"
        binding.tvQuizQuestion.text = "You scored $score out of ${questions.size}."
        binding.rgQuizOptions.visibility = View.GONE
        binding.btnQuizNext.visibility = View.GONE
        binding.btnQuizRestart.visibility = View.VISIBLE
    }
}

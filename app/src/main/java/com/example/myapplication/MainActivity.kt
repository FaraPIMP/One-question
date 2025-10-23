package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private var currentQuestionIndex = 0
    private val questions = listOf(
        Question(
            text = "Какая планета является самой большой в Солнечной системе?",
            options = listOf("Земля", "Марс", "Юпитер", "Сатурн"),
            correctAnswer = 2
        ),
        Question(
            text = "Сколько континентов на Земле?",
            options = listOf("5", "6", "7", "8"),
            correctAnswer = 2
        ),
        Question(
            text = "Какой год был первым полетом человека в космос?",
            options = listOf("1957", "1961", "1969", "1975"),
            correctAnswer = 1
        ),
        Question(
            text = "Какой океан самый большой на Земле?",
            options = listOf("Атлантический", "Индийский", "Тихий", "Северный Ледовитый"),
            correctAnswer = 2
        ),
        Question(
            text = "Сколько цветов в радуге?",
            options = listOf("5", "6", "7", "8"),
            correctAnswer = 2
        )
    )
    
    private var score = 0
    private var answered = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        loadQuestion()
        
        binding.submitButton.setOnClickListener {
            if (!answered) {
                checkAnswer()
            }
        }
        
        binding.nextButton.setOnClickListener {
            nextQuestion()
        }
    }
    
    private fun loadQuestion() {
        answered = false
        binding.radioGroup.clearCheck()
        binding.submitButton.visibility = View.VISIBLE
        binding.nextButton.visibility = View.GONE
        binding.resultText.visibility = View.GONE
        
        resetRadioButtonColors()
        
        val question = questions[currentQuestionIndex]
        binding.questionText.text = question.text
        binding.questionCounter.text = "Вопрос ${currentQuestionIndex + 1} из ${questions.size}"
        binding.scoreText.text = "Счёт: $score"
        
        binding.optionA.text = question.options[0]
        binding.optionB.text = question.options[1]
        binding.optionC.text = question.options[2]
        binding.optionD.text = question.options[3]
    }
    
    private fun checkAnswer() {
        val selectedId = binding.radioGroup.checkedRadioButtonId
        
        if (selectedId == -1) {
            Toast.makeText(this, "Пожалуйста, выберите ответ", Toast.LENGTH_SHORT).show()
            return
        }
        
        answered = true
        binding.submitButton.visibility = View.GONE
        binding.nextButton.visibility = View.VISIBLE
        binding.resultText.visibility = View.VISIBLE
        
        val selectedIndex = when (selectedId) {
            binding.optionA.id -> 0
            binding.optionB.id -> 1
            binding.optionC.id -> 2
            binding.optionD.id -> 3
            else -> -1
        }
        
        val question = questions[currentQuestionIndex]
        val correctRadioButton = when (question.correctAnswer) {
            0 -> binding.optionA
            1 -> binding.optionB
            2 -> binding.optionC
            3 -> binding.optionD
            else -> null
        }
        
        if (selectedIndex == question.correctAnswer) {
            score++
            binding.resultText.text = "Правильно! 🎉"
            binding.resultText.setTextColor(Color.parseColor("#4CAF50"))
            findViewById<RadioButton>(selectedId).setTextColor(Color.parseColor("#4CAF50"))
        } else {
            binding.resultText.text = "Неправильно! Правильный ответ: ${question.options[question.correctAnswer]}"
            binding.resultText.setTextColor(Color.parseColor("#F44336"))
            findViewById<RadioButton>(selectedId).setTextColor(Color.parseColor("#F44336"))
            correctRadioButton?.setTextColor(Color.parseColor("#4CAF50"))
        }
        
        binding.scoreText.text = "Счёт: $score"
    }
    
    private fun nextQuestion() {
        currentQuestionIndex++
        
        if (currentQuestionIndex < questions.size) {
            loadQuestion()
        } else {
            showFinalScore()
        }
    }
    
    private fun showFinalScore() {
        binding.questionText.text = "Викторина завершена!"
        binding.questionCounter.text = ""
        binding.resultText.visibility = View.VISIBLE
        binding.resultText.text = "Ваш результат: $score из ${questions.size}"
        binding.resultText.setTextColor(Color.parseColor("#2196F3"))
        binding.radioGroup.visibility = View.GONE
        binding.submitButton.visibility = View.GONE
        binding.nextButton.text = "Начать заново"
        binding.nextButton.setOnClickListener {
            restartQuiz()
        }
    }
    
    private fun restartQuiz() {
        currentQuestionIndex = 0
        score = 0
        binding.radioGroup.visibility = View.VISIBLE
        binding.nextButton.text = "Следующий вопрос"
        binding.nextButton.setOnClickListener {
            nextQuestion()
        }
        loadQuestion()
    }
    
    private fun resetRadioButtonColors() {
        val defaultColor = Color.parseColor("#000000")
        binding.optionA.setTextColor(defaultColor)
        binding.optionB.setTextColor(defaultColor)
        binding.optionC.setTextColor(defaultColor)
        binding.optionD.setTextColor(defaultColor)
    }
}

data class Question(
    val text: String,
    val options: List<String>,
    val correctAnswer: Int
)

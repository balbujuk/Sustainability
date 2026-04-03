package com.example.bailasan

import android.annotation.SuppressLint
import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class PlayActivity : AppCompatActivity() {

    private var mediaPlayer: MediaPlayer? = null
    private var score = 0
    private val correctAnswers = listOf(0, 0, 1, 2, 0, 1, 1, 0, 2, 0)
    private var currentQuestion = 1
    private lateinit var resultTextView: TextView
    private lateinit var thankYouTextView: TextView
    private val answeredQuestions = mutableSetOf<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_player)

        resultTextView = findViewById(R.id.resultTextView)
        thankYouTextView = findViewById(R.id.thankYouTextView)

        thankYouTextView.visibility = View.GONE
        resultTextView.visibility = View.GONE

        setupRadioGroups()
        enableCurrentQuestion()
    }

    private fun setupRadioGroups() {
        for (i in 1..10) {
            getRadioGroup(i)?.setOnCheckedChangeListener { group, checkedId ->
                if (checkedId != -1 && !answeredQuestions.contains(i)) {
                    handleAnswer(group, checkedId, i)
                }
            }
        }
    }

    private fun handleAnswer(group: RadioGroup, checkedId: Int, questionNumber: Int) {
        disableRadioGroup(group)
        val selectedIndex = group.indexOfChild(findViewById(checkedId))
        val isCorrect = selectedIndex == correctAnswers[questionNumber - 1]
        val selectedButton = findViewById<RadioButton>(checkedId)

        if (isCorrect) {
            selectedButton.setBackgroundColor(ContextCompat.getColor(this, R.color.correct_answer))
            score++
            playSound(R.raw.clap)
        } else {
            selectedButton.setBackgroundColor(ContextCompat.getColor(this, R.color.wrong_answer))
            playSound(R.raw.warning)
        }

        answeredQuestions.add(questionNumber)
        if (questionNumber < 10) {
            currentQuestion++
            enableCurrentQuestion()
        } else {
            showFinalResult()
        }
    }

    private fun playSound(soundResId: Int) {
        mediaPlayer?.release()
        mediaPlayer = MediaPlayer.create(this, soundResId)
        mediaPlayer?.start()
    }

    private fun disableRadioGroup(group: RadioGroup) {
        for (i in 0 until group.childCount) {
            group.getChildAt(i).isEnabled = false
        }
        group.isEnabled = false
    }

    private fun enableCurrentQuestion() {
        for (i in 1..10) {
            getRadioGroup(i)?.isEnabled = false
        }
        getRadioGroup(currentQuestion)?.isEnabled = true
    }

    @SuppressLint("SetTextI18n")
    private fun showFinalResult() {
        thankYouTextView.visibility = View.VISIBLE
        resultTextView.visibility = View.VISIBLE
        resultTextView.text = "درجتك: $score/10"

        val message = when (score) {
            in 8..10 -> "ممتاز! أنت خبير بيئي!"
            in 5..7 -> "عمل جيد! لديك معرفة جيدة!"
            else -> "استمر في التعلم عن الاستدامة!"
        }
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    private fun getRadioGroup(questionNumber: Int): RadioGroup? {
        return when (questionNumber) {
            1 -> findViewById(R.id.options1)
            2 -> findViewById(R.id.options2)
            3 -> findViewById(R.id.options3)
            4 -> findViewById(R.id.options4)
            5 -> findViewById(R.id.options5)
            6 -> findViewById(R.id.options6)
            7 -> findViewById(R.id.options7)
            8 -> findViewById(R.id.options8)
            9 -> findViewById(R.id.options9)
            10 -> findViewById(R.id.options10)
            else -> null
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
    }
}
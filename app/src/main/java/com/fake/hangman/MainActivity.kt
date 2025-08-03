package com.fake.hangman

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private val wordList = listOf("ANDROID", "MOBILE", "KOTLIN", "STUDIO", "JAVA", "APPLE", "BANANA", "ORANGE")
    private lateinit var selectedWord: String
    private lateinit var displayWord: CharArray
    private var attemptsLeft = 6

    private lateinit var wordTextView: TextView
    private lateinit var attemptsTextView: TextView
    private lateinit var resultTextView: TextView
    private lateinit var lettersLayout: GridLayout
    private lateinit var hangmanImage: ImageView
    private lateinit var newGameButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        wordTextView = findViewById(R.id.wordTextView)
        attemptsTextView = findViewById(R.id.attemptsTextView)
        resultTextView = findViewById(R.id.resultTextView)
        lettersLayout = findViewById(R.id.lettersLayout)
        hangmanImage = findViewById(R.id.hangmanImage)
        newGameButton = findViewById(R.id.newGameButton)

        newGameButton.setOnClickListener { startNewGame() }

        startNewGame()
    }

    private fun startNewGame() {
        selectedWord = wordList.random()
        displayWord = CharArray(selectedWord.length) { '_' }
        attemptsLeft = 6

        updateWordDisplay()
        updateHangmanImage()
        attemptsTextView.text = "Attempts Left: $attemptsLeft"
        resultTextView.text = ""

        lettersLayout.removeAllViews()
        for (letter in 'A'..'Z') {
            val btn = Button(this).apply {
                text = letter.toString()
                setOnClickListener { checkLetter(this) }
            }
            lettersLayout.addView(btn)
        }
    }

    private fun updateWordDisplay() {
        wordTextView.text = displayWord.joinToString(" ")
    }

    private fun checkLetter(button: Button) {
        val guessedLetter = button.text[0]
        button.isEnabled = false

        var found = false
        for (i in selectedWord.indices) {
            if (selectedWord[i] == guessedLetter) {
                displayWord[i] = guessedLetter
                found = true
            }
        }

        if (!found) {
            attemptsLeft--
        }

        updateWordDisplay()
        updateHangmanImage()
        attemptsTextView.text = "Attempts Left: $attemptsLeft"

        when {
            displayWord.joinToString("") == selectedWord -> {
                resultTextView.text = "🎉 You Win!"
                disableAllButtons()
            }
            attemptsLeft == 0 -> {
                resultTextView.text = "💀 Game Over! Word: $selectedWord"
                disableAllButtons()
            }
        }
    }

    private fun updateHangmanImage() {
        val imageResId = resources.getIdentifier("hangman${7 - attemptsLeft}", "mipmap", packageName)
        hangmanImage.setImageResource(imageResId)
    }

    private fun disableAllButtons() {
        for (i in 0 until lettersLayout.childCount) {
            lettersLayout.getChildAt(i).isEnabled = false
        }
    }
}

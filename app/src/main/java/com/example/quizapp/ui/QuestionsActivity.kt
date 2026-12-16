package com.example.quizapp.ui

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quizapp.R
import com.example.quizapp.model.Questions
import com.example.quizapp.utils.Constants

class QuestionsActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var progressBar: ProgressBar
    private lateinit var textViewProgress: TextView
    private lateinit var textViewQuestion: TextView
    private lateinit var flagImage: ImageView

    private lateinit var textViewOptionOne: TextView
    private lateinit var textViewOptionTwo: TextView
    private lateinit var textViewOptionThree: TextView
    private lateinit var textViewOptionFour: TextView
    private lateinit var submitButton: Button
    private var questionsCounter = 0
    private var selectedAnswer = 0
    private lateinit var currentQuestion: Questions
    private var answered = false
    private lateinit var questionsList: MutableList<Questions>
    private lateinit var name: String
    private var score: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_questions)

        progressBar = findViewById(R.id.progressBar)
        textViewProgress = findViewById(R.id.text_view_progress)
        textViewQuestion = findViewById(R.id.question_text_view)
        flagImage = findViewById(R.id.image_flag)
        textViewOptionOne = findViewById(R.id.textOptionOne)
        textViewOptionTwo = findViewById(R.id.textOptionTwo)
        textViewOptionThree = findViewById(R.id.textOptionThree)
        textViewOptionFour = findViewById(R.id.textOptionFour)
        submitButton = findViewById(R.id.button_next)

        textViewOptionOne.setOnClickListener(this)
        textViewOptionTwo.setOnClickListener(this)
        textViewOptionThree.setOnClickListener(this)
        textViewOptionFour.setOnClickListener(this)
        submitButton.setOnClickListener(this)


        questionsList = Constants.getQuestions()
        Log.d("QustionsActivity", "${questionsList.size}")

        setQuestion()

        if(intent.hasExtra(Constants.USER_NAME)){
            name = intent.getStringExtra(Constants.USER_NAME)!!
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setQuestion(){
        if(questionsCounter < questionsList.size){
            resetOption()
            val question = questionsList[questionsCounter]
            flagImage.setImageResource(question.image)
            progressBar.progress = questionsCounter
            progressBar.max = questionsList.size
            textViewProgress.text = "${questionsCounter+1}/${questionsList.size}"
            textViewQuestion.text = question.question
            textViewOptionOne.text = question.optionOne
            textViewOptionTwo.text = question.optionTwo
            textViewOptionThree.text = question.optionThree
            textViewOptionFour.text = question.optionFour
            submitButton.text = "Submit"
            currentQuestion = questionsList[questionsCounter]
        }else{
            submitButton.text = "Finish"
            //Going to the result activity
            Intent(this@QuestionsActivity, ResultActivity::class.java).also {
                it.putExtra(Constants.USER_NAME, name)
                it.putExtra(Constants.SCORE, score)
                it.putExtra(Constants.TOTAL_QUESTIONS, questionsList.size)
                startActivity(it)
                finish()
            }
        }

        questionsCounter++
        answered = false
    }

    private fun resetOption(){
        val options = mutableListOf<TextView>()
        options.add(textViewOptionOne)
        options.add(textViewOptionTwo)
        options.add(textViewOptionThree)
        options.add(textViewOptionFour)

        for (option in options){
            option.setTextColor(Color.parseColor("#7A8089"))
            option.typeface = Typeface.DEFAULT
            option.background = ContextCompat.getDrawable(this, R.drawable.option_border)
        }
    }

    private fun selectedOption(textView: TextView, selectedOptionNumber: Int){
        resetOption()

        selectedAnswer = selectedOptionNumber
        textView.setTextColor(Color.parseColor("#363A43"))
        textView.setTypeface(textView.typeface, Typeface.BOLD)
        textView.background = ContextCompat.getDrawable(this, R.drawable.selected_option_border)
    }

    private fun checkAnswer(){
        answered = true
        if(selectedAnswer == currentQuestion.correctAnswer){
            highlightAnswer(selectedAnswer)
            score++
        }else{
            when(selectedAnswer){
                1 -> {
                    textViewOptionOne.background = ContextCompat.getDrawable(this,R.drawable.wrong_option)
                }
                2 -> {
                    textViewOptionTwo.background = ContextCompat.getDrawable(this,R.drawable.wrong_option)
                }
                3 -> {
                    textViewOptionThree.background = ContextCompat.getDrawable(this,R.drawable.wrong_option)
                }
                4 -> {
                    textViewOptionFour.background = ContextCompat.getDrawable(this,R.drawable.wrong_option)
                }
            }
        }
        submitButton.text = "Next"
        showSolution()
    }

    private fun highlightAnswer(answer: Int){
        when(answer){
            1 -> {
                textViewOptionOne.background = ContextCompat.getDrawable(this,R.drawable.correct_option)
            }
            2 -> {
                textViewOptionTwo.background = ContextCompat.getDrawable(this,R.drawable.correct_option)
            }
            3 -> {
                textViewOptionThree.background = ContextCompat.getDrawable(this,R.drawable.correct_option)
            }
            4 -> {
                textViewOptionFour.background = ContextCompat.getDrawable(this,R.drawable.correct_option)
            }
        }
    }

    private fun showSolution(){
        selectedAnswer = currentQuestion.correctAnswer

        highlightAnswer(selectedAnswer)
    }

    override fun onClick(view: View?) {
        when(view?.id){
            R.id.textOptionOne -> {
                selectedOption(textViewOptionOne, 1)
            }

            R.id.textOptionTwo -> {
                selectedOption(textViewOptionTwo, 2)
            }

            R.id.textOptionThree -> {
                selectedOption(textViewOptionThree, 3)
            }

            R.id.textOptionFour -> {
                selectedOption(textViewOptionFour, 4)
            }

            R.id.button_next -> {
                if(selectedAnswer == 0 && answered == false) return
                if(!answered){
                    checkAnswer()
                }else{
                    setQuestion()
                }
                selectedAnswer = 0
            }
        }
    }
}
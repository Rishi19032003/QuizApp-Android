package com.example.quizapp.utils

import com.example.quizapp.R
import com.example.quizapp.model.Questions

object Constants{
    const val USER_NAME = "user_name"
    const val TOTAL_QUESTIONS = "total_questions"
    const val SCORE = "correct_answers"
    fun getQuestions(): MutableList<Questions>{
        val questions = mutableListOf<Questions>()

        val ques1 = Questions(1,"Which country does this flag belong to?",R.drawable.india, "India","Sri lanka", "Australia","Spain", 1)

        questions.add(ques1)

        val ques2 = Questions(2,"Which country does this flag belong to?",R.drawable.spain, "India","Sri lanka", "Australia","Spain", 4)

        questions.add(ques2)

        val ques3 = Questions(3,"Which country does this flag belong to?",R.drawable.usa, "India","usa", "Australia","Spain", 2)

        questions.add(ques3)

        return questions
    }
}
package com.example.app_3

import android.os.Bundle

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit
import androidx.fragment.app.replace

class MainActivity : AppCompatActivity() {
    // Флаг отображение текущего фрагмента
    private var displayFragment = "fragment-1"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Отображние по всему дисплею
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
    }

    fun btnChecker1(view: android.view.View) {
        displayFragment = "fragment-1"

        // Встроенный класс для управления фрагментами внутри activity
        // Замена fragmentContainerView на FirstFragment
        supportFragmentManager.commit {
            replace<FirstFragment>(R.id.fragmentContainerView)
        }
    }

    fun btnChecker2(view: android.view.View) {
        displayFragment = "fragment-2"

        // Встроенный класс для управления фрагментами внутри activity
        // Замена fragmentContainerView на SecondFragment
        supportFragmentManager.commit {
            replace<SecondFragment>(R.id.fragmentContainerView)
        }
    }

    fun btnChecker3(view: android.view.View) {
        // Проверка текущего фрагмента для вывода другого
        if (displayFragment == "fragment-2"){
            displayFragment = "fragment-1"
            supportFragmentManager.commit {
                replace<FirstFragment>(R.id.fragmentContainerView)
            }
        }
        else {
            displayFragment = "fragment-2"
            supportFragmentManager.commit {
                replace<SecondFragment>(R.id.fragmentContainerView)
            }
        }
    }
}
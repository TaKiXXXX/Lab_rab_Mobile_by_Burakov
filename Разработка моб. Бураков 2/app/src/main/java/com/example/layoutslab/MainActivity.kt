package com.example.layoutslab

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Переключай экран для скринов отчёта:
        // setContentView(R.layout.activity_main)      // Задания 1–3
        // setContentView(R.layout.activity_grid)      // Задание 4
        // setContentView(R.layout.activity_span)      // Задание 5
        setContentView(R.layout.activity_variant7)     // Вариант 7 (Рисунок 12)

        title = "Практическая №2 — LayoutsLab"
    }
}

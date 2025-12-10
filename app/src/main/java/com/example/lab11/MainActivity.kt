package com.example.lab11

import android.content.Context
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    
    private val handler = Handler(Looper.getMainLooper())
    private val NOTIFY_ID = 1
    
    // Объект Runnable, который вызывает метод из потока GUI
    private val doUpdateGUI = Runnable {
        val context: Context = applicationContext
        val msg = "To open mobile development!"
        val duration = Toast.LENGTH_SHORT
        Toast.makeText(context, msg, duration).show()
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // Кнопка для демонстрации Toast из фонового потока
        val btnToast = findViewById<Button>(R.id.btnToast)
        btnToast?.setOnClickListener {
            backgroundThreadProcessing()
        }
        
        // Кнопка для перехода к уведомлениям
        val btnNotifications = findViewById<Button>(R.id.btnNotifications)
        btnNotifications?.setOnClickListener {
            startActivity(android.content.Intent(this, NotificationActivity::class.java))
        }
        
        // Кнопка для перехода к локализации
        val btnLocalization = findViewById<Button>(R.id.btnLocalization)
        btnLocalization?.setOnClickListener {
            startActivity(android.content.Intent(this, LocalizationActivity::class.java))
        }
    }
    
    // Метод, который выполняется в фоновом потоке
    private fun backgroundThreadProcessing() {
        // Используем Handler для гарантии того, что уведомление Toast 
        // было вызвано в потоке GUI
        handler.post(doUpdateGUI)
    }
}


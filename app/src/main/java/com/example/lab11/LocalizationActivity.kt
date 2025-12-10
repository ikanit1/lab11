package com.example.lab11

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LocalizationActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_localization)
        
        // Все тексты берутся из строковых ресурсов
        // В зависимости от языка системы будут использоваться соответствующие строки
        val textView1 = findViewById<TextView>(R.id.textView1)
        textView1?.text = getString(R.string.localization_text_1)
        
        val textView2 = findViewById<TextView>(R.id.textView2)
        textView2?.text = getString(R.string.localization_text_2)
        
        val textView3 = findViewById<TextView>(R.id.textView3)
        textView3?.text = getString(R.string.localization_text_3)
    }
}


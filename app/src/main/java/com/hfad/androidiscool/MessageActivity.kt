package com.example.androidiscool

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.hfad.androidiscool.R


class MessageActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_message)

        // Включаем кнопку "Назад" в ActionBar/Toolbar
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Сообщение"  // Устанавливаем заголовок

        val messageText = intent.getStringExtra("MESSAGE_TEXT")
            ?: "Привет, Android разработка — это круто!"
        findViewById<TextView>(R.id.message).text = messageText

        // Настройка edge-to-edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.messageContainer)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    // Обработка нажатия на кнопку "Назад" в ActionBar
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()  // Возвращаемся на предыдущий экран
        return true
    }
}
package com.harid.ai

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val myButton: Button = findViewById(R.id.myButton)
        val myTextView: TextView = findViewById(R.id.myTextView)

        myButton.setOnClickListener {
            myTextView.text = "ยินดีต้อนรับสู่แอป Android! 🎉\nคุณกดปุ่มสำเร็จแล้ว"
        }
    }
}
package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var count = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val countTextView = findViewById<TextView>(R.id.countTextView)
        val counterButton = findViewById<Button>(R.id.counterButton)
        val decrementButton = findViewById<Button>(R.id.button)

        decrementButton.setOnClickListener {
            count--
            countTextView.text = "Count: $count"
        }

        counterButton.setOnClickListener {
            count++
            countTextView.text = "Count: $count"
        }
    }
}

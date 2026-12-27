package com.example.myfirstapp

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity
import android.graphics.Color

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setBackgroundColor(Color.WHITE)
        layout.setPadding(30, 30, 30, 30)

        val text = TextView(this)
        text.text = "Hello, Android! Laxman"
        text.textSize = 28f
        text.setTextColor(Color.BLACK)

        val button = Button(this)
        button.text = "Click Me"

        button.setOnClickListener {
            text.text = "Welcome to my first app!"
        }

        layout.addView(text)
        layout.addView(button)

        setContentView(layout)
    }
}

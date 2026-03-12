package com.example.togglebuttondemo

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.ToggleButton

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toggleButton = findViewById<ToggleButton>(R.id.toggleButton)
        val messageText = findViewById<TextView>(R.id.tvMessage)

        toggleButton.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                messageText.visibility = View.VISIBLE
            } else {
                messageText.visibility = View.GONE
            }

        }
    }
}
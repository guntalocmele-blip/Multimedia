package com.example.multimedia

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val imageButton = findViewById<Button>(R.id.imageButton)
        val audioButton = findViewById<Button>(R.id.audioButton)

        imageButton.setOnClickListener {
            startActivity(Intent(this, ImageActivity::class.java))
        }

        audioButton.setOnClickListener {
            startActivity(Intent(this, AudioActivity::class.java))
        }
    }
}

package com.example.basicloginapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val toastButton = findViewById<Button>(R.id.button3)
        toastButton.setOnClickListener {
            Toast.makeText(this, "Its Worked" , Toast.LENGTH_LONG).show()
        }
        val secondActivity = findViewById<Button>(R.id.button4)
        val username = "anand@gmail.com"
        secondActivity.setOnClickListener {
         val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("Username", username)
            startActivity(intent)
        }

    }
}
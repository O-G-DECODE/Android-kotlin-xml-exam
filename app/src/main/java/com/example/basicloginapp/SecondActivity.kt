package com.example.basicloginapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val butonId = findViewById<TextView>(R.id.textView)
        val username = intent.getStringExtra("Username")
        butonId.text = "Welcome $username"

        val exitBtn = findViewById<Button>(R.id.button)
        exitBtn.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Warning")
                .setMessage("Do you want to remove the username")
                .setPositiveButton("yes"){_,_ ->
                    butonId.text = ""
                }
                .setNegativeButton("no", null)
                .show()
        }


    }
}
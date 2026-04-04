package com.example.basicloginapp

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.basicloginapp.Fragments.FirstFragment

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
            Toast.makeText(this, "Its Worked", Toast.LENGTH_LONG).show()
        }
        val secondActivity = findViewById<Button>(R.id.button4)
        val username = "anand@gmail.com"
        secondActivity.setOnClickListener {
            var intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("Username", username)
            startActivity(intent)
        }
        val notificatiionButton = findViewById<Button>(R.id.button5)
        notificatiionButton.setOnClickListener {
            val channelId = "mychannel"
            val channel =
                NotificationChannel(channelId, "channel", NotificationManager.IMPORTANCE_DEFAULT)
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)

            val builder = NotificationCompat.Builder(this, channelId)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Exam Notification")
                .setContentText("this is a smiple notification")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            manager.notify(1, builder.build())

        }
        val fragmentBtn = findViewById<Button>(R.id.button2)
        fragmentBtn.setOnClickListener {
            val fragmentManager = supportFragmentManager
            val transaction = fragmentManager.beginTransaction()
            transaction.replace(R.id.Fragment_container, FirstFragment())
            transaction.commit()
        }

        val closeBtn = findViewById<Button>(R.id.button6)
        closeBtn.setOnClickListener {
            val fragment = supportFragmentManager.findFragmentById(R.id.Fragment_container)

            if (fragment != null) {
                supportFragmentManager.beginTransaction()
                    .remove(fragment)
                    .commit()
            }

        }

    }}

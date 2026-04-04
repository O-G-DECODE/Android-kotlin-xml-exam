package com.example.basicloginapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.example.basicloginapp.adapter.MyTabAdapter
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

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
        val tablayout = findViewById<TabLayout>(R.id.tabLayout)
        val viewPage = findViewById<ViewPager2>(R.id.view)
        viewPage.adapter = MyTabAdapter(this)
        TabLayoutMediator(tablayout, viewPage){
            tab,position ->
            when(position){
                0 -> tab.text = "Monday"
                1 -> tab.text = "Tuesday"
                2 -> tab.text = "Wednesday"
            }
        }.attach()

    }
}
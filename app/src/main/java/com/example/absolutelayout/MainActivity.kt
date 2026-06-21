package com.example.absolutelayout

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.buttonAbsoluteLayout).setOnClickListener {
            startActivity(Intent(this, AbsoluteLayoutActivity::class.java))
        }

        findViewById<Button>(R.id.buttonScrollView).setOnClickListener {
            startActivity(Intent(this, ScrollViewActivity::class.java))
        }
    }
}

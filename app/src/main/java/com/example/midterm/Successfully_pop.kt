package com.example.midterm

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity


class Successfully_pop : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_successfully_pop)

        val orderAgain = findViewById<TextView>(R.id.orderAgain)
        orderAgain.setOnClickListener {
            val intent = Intent(this, Product::class.java)
            startActivity(intent)
        }

    }
}
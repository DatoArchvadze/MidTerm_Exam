package com.example.midterm

import android.content.Intent
import android.graphics.Paint
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Product : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)
        val oldPrice = findViewById<TextView>(R.id.oldPrice)
        oldPrice.paintFlags = oldPrice.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG


        val btnAddToCart = findViewById<TextView>(R.id.btnAddCart)
        btnAddToCart.setOnClickListener {
            val txtPrice = findViewById<TextView>(R.id.priceTag)
            val price = txtPrice.text.toString().toInt()

            val imageResId = R.drawable.oil

            val intent = Intent(this, Mycart::class.java)
            intent.putExtra("product_price", price)
            intent.putExtra("product_image", imageResId)
            startActivity(intent)
        }



    }
}
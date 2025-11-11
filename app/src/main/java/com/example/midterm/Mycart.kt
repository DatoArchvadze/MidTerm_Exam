package com.example.midterm

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Mycart : AppCompatActivity() {

    private var unitPrice = 0
    private var quantity = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mycart)

        unitPrice = intent.getIntExtra("product_price", 0)
        val imageResId = intent.getIntExtra("product_image", R.color.black)




        val backBtn = findViewById<ImageView>(R.id.btnBackToProd)
        backBtn.setOnClickListener {
            val intent = Intent(this, Product::class.java)
            startActivity(intent)
        }




        val txtPrice = findViewById<TextView>(R.id.priceTag)
        val txtTotal = findViewById<TextView>(R.id.totalPrice)
        val txtQuantity = findViewById<TextView>(R.id.quantity)
        val imageView = findViewById<ImageView>(R.id.cardPhoto)

        val btnPlus = findViewById<TextView>(R.id.plus)
        val btnMinus = findViewById<TextView>(R.id.minus)

        txtPrice.text = "$${unitPrice}"
        txtQuantity.text = quantity.toString()
        txtTotal.text = "${unitPrice * quantity}"
        imageView.setImageResource(imageResId)

        btnPlus.setOnClickListener {
            quantity++
            txtQuantity.text = quantity.toString()
            txtTotal.text = "${unitPrice * quantity}"
        }

        btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                txtQuantity.text = quantity.toString()
                txtTotal.text = "${unitPrice * quantity}"
            }
        }


        val placeOrder = findViewById<TextView>(R.id.btnPlaceOrder)
        placeOrder.setOnClickListener {
            val intent = Intent(this, Successfully_pop::class.java)
            startActivity(intent)
        }


    }
}

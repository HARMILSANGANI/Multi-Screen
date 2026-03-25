package com.example.day13multiscreen

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    companion object{
        const val KEY = "com.example.day13multiscreen.MainActivity.KEY"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnorder = findViewById<Button>(R.id.btnorder)
        val et1 = findViewById<EditText>(R.id.eT1)
        val et2 = findViewById<EditText>(R.id.eT2)
        val et3 = findViewById<EditText>(R.id.eT3)
        val et4 = findViewById<EditText>(R.id.eT4)

        btnorder.setOnClickListener {

            val ordersPlaced =
                et1.text.toString() + " " +
                        et2.text.toString() + " " +
                        et3.text.toString() + " " +
                        et4.text.toString()

            val intent = Intent(this, Order::class.java)
            intent.putExtra(KEY, ordersPlaced)

            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
package com.example.username_validate

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val etName = findViewById<EditText>(R.id.etName)
        val etID = findViewById<EditText>(R.id.etID)
        val btnValidate = findViewById<Button>(R.id.btnValidate)
        val Result = findViewById<TextView>(R.id.tvResult)
        btnValidate.setOnClickListener {
            val name = etName.text.toString().trim()
            val id = etID.text.toString().trim()
            if (name.isEmpty() || id.isEmpty()) {
                Result.text = "Field cannot be empty"
                return@setOnClickListener
            }
            if (!name.matches(Regex("[a-zA-Z ]+"))) {
                Result.text = "Name should contain only alphabets"
                return@setOnClickListener
            }
            if (!id.matches(Regex("\\d{4}"))) {
                Result.text = "ID must be exactly 4 digits"
                return@setOnClickListener
            }
            Result.text = "Valid Input"
        }
    }
}
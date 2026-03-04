package com.example.quickfeedback

import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {

            val selectedId = radioGroup.checkedRadioButtonId

            if (selectedId != -1) {
                Toast.makeText(this,
                    "Thank you for your feedback!",
                    Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this,
                    "Please select a rating",
                    Toast.LENGTH_SHORT).show()
            }
        }
    }
}
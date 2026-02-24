package com.example.mycalculatorapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val num1 = findViewById<EditText>(R.id.num1)
        val num2 = findViewById<EditText>(R.id.num2)
        val result = findViewById<TextView>(R.id.result)

        val addButton = findViewById<Button>(R.id.addButton)
        val subButton = findViewById<Button>(R.id.subButton)
        val mulButton = findViewById<Button>(R.id.mulButton)
        val divButton = findViewById<Button>(R.id.divButton)
        val clearButton = findViewById<Button>(R.id.clearButton)

        addButton.setOnClickListener {
            val res = (num1.text.toString().toDoubleOrNull() ?: 0.0) +
                    (num2.text.toString().toDoubleOrNull() ?: 0.0)
            result.text = getString(R.string.result_text, res.toString())
        }

        subButton.setOnClickListener {
            val res = (num1.text.toString().toDoubleOrNull() ?: 0.0) -
                    (num2.text.toString().toDoubleOrNull() ?: 0.0)
            result.text = getString(R.string.result_text, res.toString())
        }

        mulButton.setOnClickListener {
            val res = (num1.text.toString().toDoubleOrNull() ?: 0.0) *
                    (num2.text.toString().toDoubleOrNull() ?: 0.0)
            result.text = getString(R.string.result_text, res.toString())
        }

        divButton.setOnClickListener {
            val divisor = num2.text.toString().toDoubleOrNull()
            if (divisor == null || divisor == 0.0) {
                result.text = getString(R.string.division_by_zero_error)
            } else {
                val res = (num1.text.toString().toDoubleOrNull() ?: 0.0) / divisor
                result.text = getString(R.string.result_text, res.toString())
            }
        }

        clearButton.setOnClickListener {
            num1.text.clear()
            num2.text.clear()
            result.text = getString(R.string.result_initial_text)
        }
    }
}

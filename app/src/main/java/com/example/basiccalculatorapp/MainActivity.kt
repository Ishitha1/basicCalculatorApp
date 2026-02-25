package com.example.basiccalculatorapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val number1EditText = findViewById<EditText>(R.id.number1EditText)
        val number2EditText = findViewById<EditText>(R.id.number2EditText)

        val addButton = findViewById<Button>(R.id.addButton)
        val subButton = findViewById<Button>(R.id.subButton)
        val mulButton = findViewById<Button>(R.id.mulButton)
        val divButton = findViewById<Button>(R.id.divButton)

        val resultTextView = findViewById<TextView>(R.id.resultTextView)

        addButton.setOnClickListener {
            calculate(number1EditText, number2EditText, "+", resultTextView)
        }

        subButton.setOnClickListener {
            calculate(number1EditText, number2EditText, "-", resultTextView)
        }

        mulButton.setOnClickListener {
            calculate(number1EditText, number2EditText, "*", resultTextView)
        }

        divButton.setOnClickListener {
            calculate(number1EditText, number2EditText, "/", resultTextView)
        }
    }

    private fun calculate(
        number1EditText: EditText,
        number2EditText: EditText,
        operator: String,
        resultTextView: TextView
    ) {

        val input1 = number1EditText.text.toString()
        val input2 = number2EditText.text.toString()

        if (input1.isEmpty() || input2.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show()
            return
        }

        val num1 = input1.toDouble()
        val num2 = input2.toDouble()

        val result = when (operator) {
            "+" -> num1 + num2
            "-" -> num1 - num2
            "*" -> num1 * num2
            "/" -> {
                if (num2 == 0.0) {
                    Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show()
                    return
                }
                num1 / num2
            }
            else -> 0.0
        }

        resultTextView.text = "Result: %.2f".format(result)
    }
}
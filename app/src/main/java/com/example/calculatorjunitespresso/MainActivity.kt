package com.example.calculatorjunitespresso

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calculatorjunitespresso.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val calculator = Calculator()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAdd.setOnClickListener {
            val a = binding.etNumber1.text.toString().toIntOrNull() ?: 0
            val b = binding.etNumber2.text.toString().toIntOrNull() ?: 0
            val result = calculator.add(a, b)
            binding.tvResult.text = result.toString()
        }

        binding.btnSubtract.setOnClickListener {
            val a = binding.etNumber1.text.toString().toIntOrNull() ?: 0
            val b = binding.etNumber2.text.toString().toIntOrNull() ?: 0
            val result = calculator.subtract(a, b)
            binding.tvResult.text = result.toString()
        }

        binding.btnMultiply.setOnClickListener {
            val a = binding.etNumber1.text.toString().toIntOrNull() ?: 0
            val b = binding.etNumber2.text.toString().toIntOrNull() ?: 0
            val result = calculator.multiply(a, b)
            binding.tvResult.text = result.toString()
        }

        binding.btnDivide.setOnClickListener {
            val a = binding.etNumber1.text.toString().toIntOrNull() ?: 0
            val b = binding.etNumber2.text.toString().toIntOrNull() ?: 0
            val result = try {
                calculator.divide(a, b).toString()
            } catch (e: IllegalArgumentException) {
                "Cannot divide by zero"
            }
            binding.tvResult.text = result
        }

    }
}
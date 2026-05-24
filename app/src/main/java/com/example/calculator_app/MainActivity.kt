package com.example.calculator_app

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calculator_app.databinding.ActivityMainBinding
import com.google.android.material.button.MaterialButton
import net.objecthunter.exp4j.Expression
import net.objecthunter.exp4j.ExpressionBuilder

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(binding.main.id)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<MaterialButton>(R.id.clear).setOnClickListener {
            if(binding.input.text.isNotEmpty() || binding.output.text.isNotEmpty()) {
                binding.output.text = ""
                binding.input.text = ""
            }
        }

        findViewById<MaterialButton>(R.id.btnDot).setOnClickListener {

            if(binding.input.text.isEmpty()) {

                binding.input.append("0.")

            } else {

                binding.input.append(".")
            }
        }

        val numbers : List<Int> = listOf(
            R.id.btn0,
            R.id.btn1,
            R.id.btn2,
            R.id.btn3,
            R.id.btn4,
            R.id.btn5,
            R.id.btn6,
            R.id.btn7,
            R.id.btn8,
            R.id.btn9,
        )

        for (button in numbers) {

            findViewById<MaterialButton>(button).setOnClickListener {

                val currentText = binding.input.text.toString()

                val value =
                    findViewById<MaterialButton>(button).text.toString()

                if (
                    value == "0" &&
                    currentText == "0"
                ) {

                    return@setOnClickListener
                }

                if(currentText == "0" && value != ".") {

                    binding.input.text = value

                } else {

                    binding.input.append(value)
                }
            }
        }

        val operators : List<Int> = listOf(
            R.id.plus,
            R.id.minus,
            R.id.multiply,
            R.id.divide,
            R.id.percentage
        )

        findViewById<MaterialButton>(R.id.off).setOnClickListener {
            if(binding.input.text.isNotEmpty()) {
                val newString = binding.input.text.dropLast(1)
                    .toString()
                binding.input.text = newString
            }
        }


        for(operator in operators) {

            findViewById<MaterialButton>(operator).setOnClickListener {

                val currentText = binding.input.text.toString()

                if(currentText.isNotEmpty()) {

                    val lastChar = currentText.last()

                    if(
                        lastChar != '+' &&
                        lastChar != '-' &&
                        lastChar != '*' &&
                        lastChar != '/' &&
                        lastChar != '%'
                    ) {

                        val value = findViewById<MaterialButton>(operator)
                                .text
                                .toString()


                        binding.input.append(value)
                    } else if(
                        lastChar == '+' ||
                        lastChar == '-' ||
                        lastChar == '*' ||
                        lastChar == '/' ||
                        lastChar == '%'
                    ) {
                        val newString = currentText.dropLast(1) + findViewById<MaterialButton>(operator)
                            .text
                            .toString()
                        binding.input.text = newString

                    }
                }
            }
        }

        findViewById<MaterialButton>(R.id.equal).setOnClickListener {
            try {
                var lastChar = binding.input.text.last()

                val checkOperator = when(lastChar) {
                    '+' -> true
                    '-' -> true
                    '*' -> true
                    '/' -> true
                    '%' -> true
                    else -> false
                }

                if(binding.input.text.isNotEmpty() && !checkOperator)  {
                    val  expression = binding.input.text.toString()

                    val result = ExpressionBuilder(expression).build().evaluate()

                    println("the data type is Double : ${result::class.simpleName}")

                    val longResult = result.toLong()
                    println("the data type is Int : ${longResult::class.simpleName}")

                    if(result == longResult.toDouble()) {
                        binding.output.text = longResult.toString()
                    } else {
                        binding.output.text = result.toString()
                    }
                }

            }catch (e: Exception) {
                binding.output.text = "Error"
            }
        }
    }
}
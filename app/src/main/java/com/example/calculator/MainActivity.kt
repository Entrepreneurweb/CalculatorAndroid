package com.example.calculator

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvOperation: TextView
    private lateinit var tvResult: TextView

    private var firstNumber = ""
    private var operator = ""
    private var secondNumber = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setBackgroundColor(Color.BLACK)
        root.setPadding(20, 20, 20, 20)
        root.gravity = Gravity.CENTER_VERTICAL

        tvOperation = TextView(this)
        tvOperation.setTextColor(Color.GRAY)
        tvOperation.textSize = 28f
        tvOperation.gravity = Gravity.END or Gravity.CENTER_VERTICAL
        val opParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            0,
            1f
        )
        tvOperation.layoutParams = opParams

        // TextView pour le résultat
        tvResult = TextView(this)
        tvResult.setTextColor(Color.WHITE)
        tvResult.textSize = 48f
        tvResult.gravity = Gravity.END or Gravity.CENTER_VERTICAL
        tvResult.text = "0"
        val resParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            0,
            1f
        )
        tvResult.layoutParams = resParams

        // Ajouter TextViews au layout
        root.addView(tvOperation)
        root.addView(tvResult)

        // Space flexible pour centrer la grille
        val spaceTop = Space(this)
        spaceTop.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            0,
            0.3f
        )
        root.addView(spaceTop)

        // GridLayout pour les boutons
        val grid = GridLayout(this)
        grid.columnCount = 4
        grid.rowCount = 5
        grid.alignmentMode = GridLayout.ALIGN_MARGINS
        grid.useDefaultMargins = true

        val buttons = arrayOf(
            "AC", "+/-", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "="
        )

        for (value in buttons) {
            val btn = Button(this)
            btn.text = value
            btn.textSize = 22f
            btn.setTextColor(Color.WHITE)


            val shape = GradientDrawable()
            shape.shape = GradientDrawable.OVAL
            when (value) {
                "+", "-", "*", "/", "=" -> shape.setColor(Color.parseColor("#FF9500"))
                "AC", "+/-", "%" -> shape.setColor(Color.parseColor("#A5A5A5"))
                else -> shape.setColor(Color.parseColor("#333333"))
            }
            btn.background = shape

            val params = GridLayout.LayoutParams()
            params.width = 200
            params.height = 200
            params.setMargins(10, 10, 10, 10)


            if (value == "0") {
                params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 2)
            }

            btn.layoutParams = params
            btn.setOnClickListener { handleInput(value) }

            grid.addView(btn)
        }

        root.addView(grid)

        val spaceBottom = Space(this)
        spaceBottom.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            0,
            0.3f
        )
        root.addView(spaceBottom)

        setContentView(root)
    }

    private fun handleInput(value: String) {
        when (value) {
            "AC" -> clear()
            "+", "-", "*", "/" -> chooseOperator(value)
            "=" -> calculate()
            else -> appendNumber(value)
        }
    }

    private fun appendNumber(num: String) {
        if (operator.isEmpty()) {
            firstNumber += num
            tvOperation.text = firstNumber
        } else {
            secondNumber += num
            tvOperation.text = "$firstNumber $operator $secondNumber"
        }
    }

    private fun chooseOperator(op: String) {
        if (firstNumber.isNotEmpty()) {
            operator = op
            tvOperation.text = "$firstNumber $operator"
        }
    }

    private fun calculate() {
        if (firstNumber.isEmpty() || secondNumber.isEmpty()) return
        val a = firstNumber.toDouble()
        val b = secondNumber.toDouble()
        val result = when (operator) {
            "+" -> a + b
            "-" -> a - b
            "*" -> a * b
            "/" -> a / b
            else -> 0.0
        }
        tvResult.text = result.toString()
        firstNumber = result.toString()
        operator = ""
        secondNumber = ""
    }

    private fun clear() {
        firstNumber = ""
        operator = ""
        secondNumber = ""
        tvResult.text = "0"
        tvOperation.text = ""
    }
}
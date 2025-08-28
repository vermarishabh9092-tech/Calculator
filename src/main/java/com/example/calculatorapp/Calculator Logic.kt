package com.example.calculatorapp.CalculatorLogic

fun calculate (a: Double, b: Double, operator: String):String {
    when (operator) {
        "+" -> return (a + b).toString()
        "-" -> return (a - b).toString()
        "*" -> return (a * b).toString()
        "/" -> if (b == 0.0) {
            return "Error: Division by zero"
        } else {
            return (a / b).toString()
        }
        "%" -> return (a % b).toString()
        else -> return "Invalid operator"
    }
}
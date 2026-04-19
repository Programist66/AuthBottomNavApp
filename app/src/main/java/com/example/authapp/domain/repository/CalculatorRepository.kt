package com.example.authapp.domain.repository

interface CalculatorRepository {
    fun evaluate(expression: String): Double
}

package com.example.authapp.data.repository

import com.example.authapp.domain.repository.CalculatorRepository
import net.objecthunter.exp4j.ExpressionBuilder

class CalculatorRepositoryImpl : CalculatorRepository {
    override fun evaluate(expression: String): Double {
        return try {
            val expr = ExpressionBuilder(expression).build()
            expr.evaluate()
        } catch (e: Exception) {
            throw IllegalArgumentException("Ошибка: ${e.message}")
        }
    }
}

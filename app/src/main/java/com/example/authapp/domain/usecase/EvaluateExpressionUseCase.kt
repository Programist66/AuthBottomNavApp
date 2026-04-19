package com.example.authapp.domain.usecase

import com.example.authapp.domain.repository.CalculatorRepository

class EvaluateExpressionUseCase(private val repository: CalculatorRepository) {
    operator fun invoke(expression: String): Double {
        return repository.evaluate(expression)
    }
}

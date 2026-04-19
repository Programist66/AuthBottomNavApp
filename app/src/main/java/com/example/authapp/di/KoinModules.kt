package com.example.authapp.di

import com.example.authapp.data.repository.CalculatorRepositoryImpl
import com.example.authapp.domain.repository.CalculatorRepository
import com.example.authapp.domain.usecase.EvaluateExpressionUseCase
import com.example.authapp.presentation.viewmodel.CalculatorViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val dataModule = module {
    single<CalculatorRepository> { CalculatorRepositoryImpl() }
}

val domainModule = module {
    factory { EvaluateExpressionUseCase(get()) }
}

val presentationModule = module {
    viewModel { CalculatorViewModel(get()) }
}

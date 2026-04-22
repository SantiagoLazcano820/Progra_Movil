package com.ucb.app.di

import com.ucb.app.dollar.domain.usecase.CreateDollarUseCase
import com.ucb.app.dollar.domain.usecase.GetDollarListUsecase
import com.ucb.app.fakestore.domain.usecase.GetProductsUseCase
import com.ucb.app.github.domain.usecase.GetAvatarUseCase
import com.ucb.app.movie.domain.usecase.GetMoviesUseCase
import com.ucb.app.portfolio.domain.usecase.GetCryptoPortfolioUseCase
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val domainModule = module {
    singleOf(::GetAvatarUseCase)
    singleOf(::GetMoviesUseCase)
    singleOf(::GetProductsUseCase)
    singleOf(::GetDollarListUsecase)
    singleOf(::CreateDollarUseCase)
    singleOf(::GetCryptoPortfolioUseCase)
}
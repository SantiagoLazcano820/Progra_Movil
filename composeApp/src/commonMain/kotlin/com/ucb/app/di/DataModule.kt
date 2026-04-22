package com.ucb.app.di

import com.ucb.app.dollar.data.datasource.DollarLocalDataSource
import com.ucb.app.dollar.data.repository.DollarRepositoryImpl
import com.ucb.app.dollar.data.service.DbService
import com.ucb.app.dollar.domain.repository.DollarRepository
import com.ucb.app.fakestore.data.datasource.FakeStoreRemoteDatasource
import com.ucb.app.fakestore.data.repository.FakeStoreRepositoryImpl
import com.ucb.app.fakestore.data.service.FakeStoreService
import com.ucb.app.fakestore.domain.repository.FakeStoreRepository
import com.ucb.app.github.data.datasource.GithubRemoteDataSource
import com.ucb.app.github.data.repository.GithubRepositoryImpl
import com.ucb.app.github.data.service.GitHubApiService
import com.ucb.app.github.domain.repository.GithubRepository
import com.ucb.app.movie.data.datasource.MovieRemoteDatasource
import com.ucb.app.movie.data.repository.MovieRepositoryImpl
import com.ucb.app.movie.data.service.MovieService
import com.ucb.app.movie.domain.repository.MovieRepository
import com.ucb.app.portfolio.data.datasource.FirebaseManager
import com.ucb.app.portfolio.data.repository.CryptoRepositoryImpl
import com.ucb.app.portfolio.data.service.CryptoService
import com.ucb.app.portfolio.domain.repository.PortfolioRepository
import kotlinx.coroutines.NonCancellable.get
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val dataModule = module {
    singleOf(::GitHubApiService).bind<GithubRemoteDataSource>()
    singleOf(::GithubRepositoryImpl).bind<GithubRepository>()
    singleOf(::MovieRepositoryImpl).bind<MovieRepository>()
    singleOf(::MovieService).bind<MovieRemoteDatasource>()
    singleOf(::FakeStoreService).bind<FakeStoreRemoteDatasource>()
    singleOf(::FakeStoreRepositoryImpl).bind<FakeStoreRepository>()
    singleOf(::DollarRepositoryImpl).bind<DollarRepository>()
    singleOf(::DbService).bind<DollarLocalDataSource>()
    singleOf(::FirebaseManager)
    singleOf(::CryptoService)
    singleOf(::CryptoRepositoryImpl).bind<PortfolioRepository>()
}
package com.ucb.app.di

import com.ucb.app.core.data.db.AppDatabase
import com.ucb.app.core.data.db.getDatabaseBuilder
import com.ucb.app.core.data.db.getRoomDatabase
import org.koin.dsl.module

actual val platformModule = module {
    single<AppDatabase> {
        getRoomDatabase(getDatabaseBuilder())
    }

    single { get<AppDatabase>().getDao() }
}
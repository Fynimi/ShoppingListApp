package com.example.myapplication.di

import androidx.room.Room
import com.example.myapplication.data.AppDatabase
import com.example.myapplication.data.ThemePreferences
import com.example.myapplication.ui.ShoppingViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "shopping_db"
        ).build()
    }

    single { get<AppDatabase>().shoppingDao() }

    single { ThemePreferences(androidContext()) }

    viewModel { ShoppingViewModel(get(), get()) }
}
package com.example.pdm_taller3_00107117.data

import android.content.Context
import com.example.pdm_taller3_00107117.data.database.AppDatabase
import com.example.pdm_taller3_00107117.data.repository.OptionRepository
import com.example.pdm_taller3_00107117.data.repository.OptionRepositoryImpl

class AppProvider(context: Context) {

    private val appDatabase = AppDatabase.getDatabase(context)
    private val optionDao = appDatabase.optionDao()

    private val optionRepository: OptionRepository =
        OptionRepositoryImpl(optionDao)

    fun provideOptionRepository(): OptionRepository {
        return optionRepository
    }
}
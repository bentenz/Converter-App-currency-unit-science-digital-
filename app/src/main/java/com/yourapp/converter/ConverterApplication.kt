package com.yourapp.converter

import android.app.Application
import androidx.room.Room
import com.yourapp.converter.data.api.CurrencyApiService
import com.yourapp.converter.data.db.ConverterDatabase
import com.yourapp.converter.data.repository.CurrencyRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ConverterApplication : Application() {
    companion object {
        private lateinit var instance: ConverterApplication
        fun getInstance() = instance
    }

    val database: ConverterDatabase by lazy {
        Room.databaseBuilder(
            this,
            ConverterDatabase::class.java,
            "converter_db"
        ).fallbackToDestructiveMigration()
            .build()
    }

    val currencyRepository: CurrencyRepository by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.exchangerate-api.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(CurrencyApiService::class.java)
        CurrencyRepository(apiService, database)
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
    }
}

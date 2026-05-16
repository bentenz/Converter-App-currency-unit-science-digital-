package com.yourapp.converter.data.repository

import com.google.gson.Gson
import com.yourapp.converter.data.api.CurrencyApiService
import com.yourapp.converter.data.db.ConverterDatabase
import com.yourapp.converter.data.db.ExchangeRateEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CurrencyRepository(
    private val apiService: CurrencyApiService,
    private val database: ConverterDatabase
) {
    private val gson = Gson()

    suspend fun getExchangeRates(base: String): Map<String, Double> {
        return try {
            val response = apiService.getLatestRates(base)
            val entity = ExchangeRateEntity(
                base = base,
                rates = gson.toJson(response.rates),
                timestamp = System.currentTimeMillis()
            )
            database.exchangeRateDao().insertOrUpdate(entity)
            response.rates
        } catch (e: Exception) {
            // Fallback to cached data
            val cached = database.exchangeRateDao().getRateByBase(base)
            if (cached != null) {
                gson.fromJson(cached.rates, Map::class.java) as Map<String, Double>
            } else {
                emptyMap()
            }
        }
    }

    fun getExchangeRatesFlow(base: String): Flow<Map<String, Double>?> {
        return database.exchangeRateDao().getRateByBaseFlow(base).map { entity ->
            entity?.let {
                gson.fromJson(it.rates, Map::class.java) as Map<String, Double>
            }
        }
    }

    companion object {
        val COMMON_CURRENCIES = listOf(
            "USD", "EUR", "GBP", "JPY", "CHF", "CAD", "AUD", "NZD",
            "CNY", "INR", "IDR", "THB", "SGD", "MYR", "PHP", "VND",
            "KRW", "TWD", "HKD", "MXN", "BRL", "ZAR", "RUB", "SEK",
            "NOK", "DKK", "PLN", "CZK", "HUF", "RON", "BGN", "HRK"
        )

        val CURRENCY_NAMES = mapOf(
            "USD" to "US Dollar",
            "EUR" to "Euro",
            "GBP" to "British Pound",
            "JPY" to "Japanese Yen",
            "CHF" to "Swiss Franc",
            "CAD" to "Canadian Dollar",
            "AUD" to "Australian Dollar",
            "NZD" to "New Zealand Dollar",
            "CNY" to "Chinese Yuan",
            "INR" to "Indian Rupee",
            "IDR" to "Indonesian Rupiah",
            "THB" to "Thai Baht",
            "SGD" to "Singapore Dollar",
            "MYR" to "Malaysian Ringgit",
            "PHP" to "Philippine Peso",
            "VND" to "Vietnamese Dong",
            "KRW" to "South Korean Won",
            "TWD" to "New Taiwan Dollar",
            "HKD" to "Hong Kong Dollar",
            "MXN" to "Mexican Peso",
            "BRL" to "Brazilian Real",
            "ZAR" to "South African Rand",
            "RUB" to "Russian Ruble",
            "SEK" to "Swedish Krona",
            "NOK" to "Norwegian Krone",
            "DKK" to "Danish Krone",
            "PLN" to "Polish Zloty",
            "CZK" to "Czech Koruna",
            "HUF" to "Hungarian Forint",
            "RON" to "Romanian Leu",
            "BGN" to "Bulgarian Lev",
            "HRK" to "Croatian Kuna"
        )
    }
}

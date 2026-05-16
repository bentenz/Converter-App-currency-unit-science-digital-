package com.yourapp.converter.data.model

data class CurrencyRates(
    val rates: Map<String, Double>,
    val base: String,
    val date: String
)

data class Currency(
    val code: String,
    val name: String,
    val symbol: String
)

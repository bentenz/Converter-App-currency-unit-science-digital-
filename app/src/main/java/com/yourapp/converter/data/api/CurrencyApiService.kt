package com.yourapp.converter.data.api

import com.yourapp.converter.data.model.CurrencyRates
import retrofit2.http.GET
import retrofit2.http.Path

interface CurrencyApiService {
    @GET("v4/latest/{base}")
    suspend fun getLatestRates(@Path("base") base: String): CurrencyRates
}

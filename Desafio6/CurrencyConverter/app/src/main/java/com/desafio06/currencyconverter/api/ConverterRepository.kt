package com.desafio06.currencyconverter.api

import com.desafio06.currencyconverter.model.ExchangeRateResponse
import retrofit2.Response

class ConverterRepository {
    private val API_KEY = "04cfd1ca335a0f61e04d7f46"

    suspend fun getExchangeRates(baseCurrency: String): Response<ExchangeRateResponse> {
        return RetrofitInstance.api.getLatestRates(API_KEY, baseCurrency)
    }

    fun convert(amount: Double, rate: Double): Double {
        return amount * rate
    }
}

package com.desafio06.currencyconverter.model

import com.google.gson.annotations.SerializedName

data class ExchangeRateResponse(
    @SerializedName("result") val result: String,
    @SerializedName("base_code") val baseCode: String,
    @SerializedName("conversion_rates") val conversionRates: Map<String, Double>
)

data class Currency(
    val code: String,
    val name: String,
    val flag: String
)

data class ConversionResult(
    val fromCurrency: String,
    val toCurrency: String,
    val fromAmount: Double,
    val toAmount: Double,
    val rate: Double
)

object CurrencyList {
    val currencies = listOf(
        Currency("BRL", "Real Brasileiro", "🇧🇷"),
        Currency("USD", "Dólar Americano", "🇺🇸"),
        Currency("EUR", "Euro", "🇪🇺"),
        Currency("GBP", "Libra Esterlina", "🇬🇧"),
        Currency("JPY", "Iene Japonês", "🇯🇵"),
        Currency("CAD", "Dólar Canadense", "🇨🇦"),
        Currency("AUD", "Dólar Australiano", "🇦🇺"),
        Currency("CHF", "Franco Suíço", "🇨🇭"),
        Currency("CNY", "Yuan Chinês", "🇨🇳"),
        Currency("ARS", "Peso Argentino", "🇦🇷"),
        Currency("MXN", "Peso Mexicano", "🇲🇽"),
        Currency("CLP", "Peso Chileno", "🇨🇱"),
        Currency("COP", "Peso Colombiano", "🇨🇴"),
        Currency("PEN", "Sol Peruano", "🇵🇪"),
        Currency("UYU", "Peso Uruguaio", "🇺🇾"),
        Currency("BOB", "Boliviano", "🇧🇴"),
        Currency("PYG", "Guarani Paraguaio", "🇵🇾"),
        Currency("VES", "Bolívar Venezuelano", "🇻🇪"),
        Currency("KRW", "Won Sul-Coreano", "🇰🇷"),
        Currency("INR", "Rupia Indiana", "🇮🇳"),
        Currency("RUB", "Rublo Russo", "🇷🇺"),
        Currency("ZAR", "Rand Sul-Africano", "🇿🇦"),
        Currency("NOK", "Coroa Norueguesa", "🇳🇴"),
        Currency("SEK", "Coroa Sueca", "🇸🇪"),
        Currency("DKK", "Coroa Dinamarquesa", "🇩🇰"),
        Currency("NZD", "Dólar Neozelandês", "🇳🇿"),
        Currency("SGD", "Dólar de Singapura", "🇸🇬"),
        Currency("HKD", "Dólar de Hong Kong", "🇭🇰"),
        Currency("TRY", "Lira Turca", "🇹🇷"),
        Currency("SAR", "Riyal Saudita", "🇸🇦")
    )

    fun getByCode(code: String): Currency? = currencies.find { it.code == code }
    fun getName(code: String): String = getByCode(code)?.name ?: code
    fun getFlag(code: String): String = getByCode(code)?.flag ?: "🌍"
}

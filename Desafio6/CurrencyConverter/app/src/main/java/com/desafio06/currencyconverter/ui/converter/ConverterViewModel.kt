package com.desafio06.currencyconverter.ui.converter

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.desafio06.currencyconverter.api.ConverterRepository
import com.desafio06.currencyconverter.model.ConversionResult
import kotlinx.coroutines.launch

sealed class ConverterUiState {
    object Loading : ConverterUiState()
    data class Success(val results: List<ConversionResult>) : ConverterUiState()
    data class Error(val message: String) : ConverterUiState()
    object Idle : ConverterUiState()
}

class ConverterViewModel : ViewModel() {

    private val repository = ConverterRepository()

    private val _uiState = MutableLiveData<ConverterUiState>(ConverterUiState.Idle)
    val uiState: LiveData<ConverterUiState> = _uiState

    // Moeda de origem selecionada
    private val _fromCurrency = MutableLiveData("BRL")
    val fromCurrency: LiveData<String> = _fromCurrency

    // Lista de moedas de destino selecionadas
    private val _toCurrencies = MutableLiveData<List<String>>(listOf("USD", "EUR"))
    val toCurrencies: LiveData<List<String>> = _toCurrencies

    fun setFromCurrency(code: String) {
        _fromCurrency.value = code
    }

    fun setToCurrencies(codes: List<String>) {
        _toCurrencies.value = codes
    }

    fun addToCurrency(code: String) {
        val current = _toCurrencies.value?.toMutableList() ?: mutableListOf()
        if (!current.contains(code)) {
            current.add(code)
            _toCurrencies.value = current
        }
    }

    fun removeToCurrency(code: String) {
        val current = _toCurrencies.value?.toMutableList() ?: mutableListOf()
        current.remove(code)
        _toCurrencies.value = current
    }

    fun convert(amount: Double) {
        val from = _fromCurrency.value ?: return
        val targets = _toCurrencies.value ?: return

        if (targets.isEmpty()) {
            _uiState.value = ConverterUiState.Error("Selecione ao menos uma moeda de destino")
            return
        }

        _uiState.value = ConverterUiState.Loading

        viewModelScope.launch {
            try {
                val response = repository.getExchangeRates(from)
                if (response.isSuccessful) {
                    val rates = response.body()?.conversionRates ?: emptyMap()
                    val results = targets.mapNotNull { target ->
                        val rate = rates[target]
                        if (rate != null) {
                            ConversionResult(
                                fromCurrency = from,
                                toCurrency = target,
                                fromAmount = amount,
                                toAmount = repository.convert(amount, rate),
                                rate = rate
                            )
                        } else null
                    }
                    _uiState.value = ConverterUiState.Success(results)
                } else {
                    _uiState.value = ConverterUiState.Error("Erro ao buscar taxas: ${response.code()}")
                }
            } catch (e: Exception) {
                _uiState.value = ConverterUiState.Error("Erro de conexão: ${e.message}")
            }
        }
    }
}

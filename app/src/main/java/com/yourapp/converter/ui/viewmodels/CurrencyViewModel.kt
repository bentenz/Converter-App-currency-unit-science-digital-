package com.yourapp.converter.ui.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yourapp.converter.data.repository.CurrencyRepository
import kotlinx.coroutines.launch

class CurrencyViewModel(private val repository: CurrencyRepository) : ViewModel() {
    private val _rates = MutableLiveData<Map<String, Double>>(emptyMap())
    val rates: LiveData<Map<String, Double>> = _rates

    private val _loading = MutableLiveData<Boolean>(false)
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>(null)
    val error: LiveData<String?> = _error

    fun loadRates(base: String) {
        viewModelScope.launch {
            _loading.value = true
            try {
                val newRates = repository.getExchangeRates(base)
                _rates.value = newRates
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }

    fun convertCurrency(amount: Double, fromRate: Double, toRate: Double): Double {
        if (fromRate == 0.0) return 0.0
        return (amount / fromRate) * toRate
    }
}

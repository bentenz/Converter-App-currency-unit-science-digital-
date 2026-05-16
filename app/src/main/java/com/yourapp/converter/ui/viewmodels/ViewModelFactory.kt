package com.yourapp.converter.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.yourapp.converter.ConverterApplication
import com.yourapp.converter.data.repository.CurrencyRepository

class ViewModelFactory(private val currencyRepository: CurrencyRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(CurrencyViewModel::class.java) -> {
                CurrencyViewModel(currencyRepository) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}

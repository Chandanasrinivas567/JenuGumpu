package com.jenugroup.app.ui.price

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.jenugroup.app.data.local.entity.Price
import com.jenugroup.app.data.repository.HoneyRepository
import kotlinx.coroutines.launch

class PriceMonitorViewModel(private val repository: HoneyRepository) : ViewModel() {
    
    val allPrices = repository.allPrices.asLiveData()
    
    fun savePrice(marketName: String, floralSource: String, pricePerKg: Double) {
        viewModelScope.launch {
            val price = Price(
                date = System.currentTimeMillis(),
                marketName = marketName,
                floralSource = floralSource,
                pricePerKg = pricePerKg
            )
            repository.insertPrice(price)
        }
    }
}

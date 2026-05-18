package com.jenugroup.app.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.jenugroup.app.data.repository.HoneyRepository

class DashboardViewModel(private val repository: HoneyRepository) : ViewModel() {
    
    val allHarvests = repository.allHarvests.asLiveData()
    val allBatches = repository.allBatches.asLiveData()
    val allPrices = repository.allPrices.asLiveData()
    
    // Add logic to calculate total stock, etc.
}

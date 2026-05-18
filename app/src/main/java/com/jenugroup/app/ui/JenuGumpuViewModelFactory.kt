package com.jenugroup.app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.jenugroup.app.data.repository.HoneyRepository
import com.jenugroup.app.ui.dashboard.DashboardViewModel
import com.jenugroup.app.ui.harvest.HarvestLogViewModel
import com.jenugroup.app.ui.batch.BatchTrackingViewModel
import com.jenugroup.app.ui.price.PriceMonitorViewModel

class JenuGumpuViewModelFactory(private val repository: HoneyRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DashboardViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DashboardViewModel(repository) as T
        }
        if (modelClass.isAssignableFrom(HarvestLogViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HarvestLogViewModel(repository) as T
        }
        if (modelClass.isAssignableFrom(BatchTrackingViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BatchTrackingViewModel(repository) as T
        }
        if (modelClass.isAssignableFrom(PriceMonitorViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PriceMonitorViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

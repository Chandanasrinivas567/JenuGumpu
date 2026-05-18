package com.jenugroup.app.ui.harvest

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jenugroup.app.data.local.entity.Harvest
import com.jenugroup.app.data.repository.HoneyRepository
import kotlinx.coroutines.launch

class HarvestLogViewModel(private val repository: HoneyRepository) : ViewModel() {
    
    fun saveHarvest(date: Long, floralSource: String, grade: String, quantityKg: Double) {
        viewModelScope.launch {
            val harvest = Harvest(
                date = date,
                floralSource = floralSource,
                grade = grade,
                quantityKg = quantityKg
            )
            repository.insertHarvest(harvest)
        }
    }
}

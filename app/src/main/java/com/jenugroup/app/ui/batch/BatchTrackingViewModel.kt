package com.jenugroup.app.ui.batch

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.jenugroup.app.data.local.entity.Batch
import com.jenugroup.app.data.repository.HoneyRepository
import kotlinx.coroutines.launch
import java.util.UUID

class BatchTrackingViewModel(private val repository: HoneyRepository) : ViewModel() {
    
    val allBatches = repository.allBatches.asLiveData()
    
    private fun generateBlockchainHash(input: String): String {
        val bytes = java.security.MessageDigest.getInstance("SHA-256").digest(input.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }

    fun generateBatch(totalQuantityKg: Double) {
        viewModelScope.launch {
            val batchId = "BATCH-" + UUID.randomUUID().toString().take(6).uppercase()
            val timestamp = System.currentTimeMillis()
            val hashInput = "$batchId-$timestamp-$totalQuantityKg"
            val bHash = "0x" + generateBlockchainHash(hashInput)
            
            val batch = Batch(
                id = batchId,
                dateCreated = timestamp,
                totalQuantityKg = totalQuantityKg,
                status = "Pending",
                blockchainHash = bHash
            )
            repository.insertBatch(batch)
        }
    }
}

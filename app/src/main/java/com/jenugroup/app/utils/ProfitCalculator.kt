package com.jenugroup.app.utils

import com.jenugroup.app.data.local.entity.Batch
import com.jenugroup.app.data.local.entity.Price

object ProfitCalculator {

    /**
     * Estimates total potential income based on unsold batches and current average prices.
     */
    fun estimatePotentialIncome(batches: List<Batch>, prices: List<Price>): Double {
        val unsoldBatches = batches.filter { it.status.equals("Pending", ignoreCase = true) }
        val totalUnsoldKg = unsoldBatches.sumOf { it.totalQuantityKg }

        if (prices.isEmpty()) return 0.0

        // In a more advanced version, this would map floral source to specific prices.
        // For the prototype, we just use the average recent price.
        val averagePricePerKg = prices.map { it.pricePerKg }.average()

        return totalUnsoldKg * averagePricePerKg
    }
}

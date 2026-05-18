package com.jenugroup.app.data.repository

import com.jenugroup.app.data.local.dao.BatchDao
import com.jenugroup.app.data.local.dao.HarvestDao
import com.jenugroup.app.data.local.dao.PriceDao
import com.jenugroup.app.data.local.entity.Batch
import com.jenugroup.app.data.local.entity.Harvest
import com.jenugroup.app.data.local.entity.Price
import kotlinx.coroutines.flow.Flow

class HoneyRepository(
    private val harvestDao: HarvestDao,
    private val batchDao: BatchDao,
    private val priceDao: PriceDao
) {

    val allHarvests: Flow<List<Harvest>> = harvestDao.getAllHarvests()
    val allBatches: Flow<List<Batch>> = batchDao.getAllBatches()
    val allPrices: Flow<List<Price>> = priceDao.getAllPrices()

    suspend fun insertHarvest(harvest: Harvest) {
        harvestDao.insertHarvest(harvest)
    }

    suspend fun insertBatch(batch: Batch) {
        batchDao.insertBatch(batch)
    }

    suspend fun insertPrice(price: Price) {
        priceDao.insertPrice(price)
    }

    suspend fun updateHarvest(harvest: Harvest) {
        harvestDao.updateHarvest(harvest)
    }

    suspend fun deleteHarvest(harvestId: Int) {
        harvestDao.deleteHarvest(harvestId)
    }
}

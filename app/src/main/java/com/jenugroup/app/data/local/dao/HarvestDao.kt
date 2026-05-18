package com.jenugroup.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.jenugroup.app.data.local.entity.Harvest
import kotlinx.coroutines.flow.Flow

@Dao
interface HarvestDao {
    @Query("SELECT * FROM harvests ORDER BY date DESC")
    fun getAllHarvests(): Flow<List<Harvest>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHarvest(harvest: Harvest)

    @Update
    suspend fun updateHarvest(harvest: Harvest)

    @Query("DELETE FROM harvests WHERE id = :harvestId")
    suspend fun deleteHarvest(harvestId: Int)
}

package com.jenugroup.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.jenugroup.app.data.local.dao.BatchDao
import com.jenugroup.app.data.local.dao.HarvestDao
import com.jenugroup.app.data.local.dao.PriceDao
import com.jenugroup.app.data.local.entity.Batch
import com.jenugroup.app.data.local.entity.Harvest
import com.jenugroup.app.data.local.entity.Price

@Database(entities = [Harvest::class, Batch::class, Price::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun harvestDao(): HarvestDao
    abstract fun batchDao(): BatchDao
    abstract fun priceDao(): PriceDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "jenu_gumpu_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}

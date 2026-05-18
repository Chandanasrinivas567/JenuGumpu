package com.jenugroup.app

import android.app.Application
import com.jenugroup.app.data.local.AppDatabase
import com.jenugroup.app.data.repository.HoneyRepository

class JenuGumpuApplication : Application() {
    
    // Using by lazy so the database and the repository are only created when they're needed
    // rather than when the application starts
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { 
        HoneyRepository(
            database.harvestDao(), 
            database.batchDao(), 
            database.priceDao()
        ) 
    }
}

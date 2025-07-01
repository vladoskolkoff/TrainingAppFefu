package university.fefu.trainingappfefu

import android.app.Application
import androidx.room.Room
import university.fefu.trainingappfefu.data.AppDatabase

class Activity_App : Application() {
    val database: AppDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        )
        .fallbackToDestructiveMigration()
        .build()
    }
} 
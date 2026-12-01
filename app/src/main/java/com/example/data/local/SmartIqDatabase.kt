package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        QuestionEntity::class,
        TestAttemptEntity::class,
        AttemptAnswerEntity::class,
        ActiveSessionEntity::class,
        AchievementEntity::class,
        UserProfileEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class SmartIqDatabase : RoomDatabase() {
    abstract fun smartIqDao(): SmartIqDao

    companion object {
        @Volatile
        private var INSTANCE: SmartIqDatabase? = null

        fun getInstance(context: Context): SmartIqDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    SmartIqDatabase::class.java,
                    "smart_iq_test.db"
                ).fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}

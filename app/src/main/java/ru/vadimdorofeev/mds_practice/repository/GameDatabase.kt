package ru.vadimdorofeev.mds_practice.repository

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import ru.vadimdorofeev.mds_practice.entity.ScoreRecord

@Database(entities = [ScoreRecord::class], version = 1, exportSchema = false)
@TypeConverters(ScoreRecord.TypeConverter::class)
abstract class GameDatabase : RoomDatabase() {
    abstract fun scoreRecordDAO(): ScoreRecordDAO
}
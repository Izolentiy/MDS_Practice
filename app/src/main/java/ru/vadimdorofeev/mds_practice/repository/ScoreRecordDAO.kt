package ru.vadimdorofeev.mds_practice.repository

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import ru.vadimdorofeev.mds_practice.entity.ScoreRecord

@Dao
interface ScoreRecordDAO {
    @Insert(onConflict = REPLACE)
    suspend fun insertRecord(record: ScoreRecord)

    @Insert(onConflict = REPLACE)
    suspend fun insertRecords(records: List<ScoreRecord>)

    @Query("select * from score_record order by score desc")
    fun getAllRecordsFlow(): Flow<List<ScoreRecord>>

    @Query("select * from score_record order by score desc")
    fun getAllRecords(): List<ScoreRecord>

    @Query("select * from score_record where isLocal=0 order by score desc")
    fun getGlobalRecordsFlow(): Flow<List<ScoreRecord>>

    @Query("select * from score_record where isLocal=1 order by score desc")
    fun getLocalRecordsFlow(): Flow<List<ScoreRecord>>

    @Query("select * from score_record where isLocal=0 order by score desc")
    fun getGlobalRecords(): List<ScoreRecord>

    @Query("select * from score_record where isLocal=1 order by score desc")
    fun getLocalRecords(): List<ScoreRecord>
}
package ru.vadimdorofeev.mds_practice.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import ru.vadimdorofeev.mds_practice.entity.ScoreRecord

class ScoreRecordRepository(
    private val scoreRecordDAO: ScoreRecordDAO,
    private val remoteRecordService: RemoteRecordService
) {
    fun localLeaderboard(): Flow<List<ScoreRecord>> = scoreRecordDAO
        .getLocalRecordsFlow()
        .flowOn(Dispatchers.IO)

    fun globalLeaderboard(): Flow<List<ScoreRecord>> = flow {
        val globalFromDB = scoreRecordDAO.getGlobalRecords()
        if (globalFromDB.isEmpty()) {
            val globalFromAPI = remoteRecordService.loadGlobalRecords().body() ?: emptyList()
            scoreRecordDAO.insertRecords(globalFromAPI)
        }
        emitAll(scoreRecordDAO.getGlobalRecordsFlow())
    }.flowOn(Dispatchers.IO)

    suspend fun saveLocalRecord(record: ScoreRecord) {
        scoreRecordDAO.insertRecord(record)
    }
}
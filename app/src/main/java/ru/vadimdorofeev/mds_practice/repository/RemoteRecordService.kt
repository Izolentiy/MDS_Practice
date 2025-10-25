package ru.vadimdorofeev.mds_practice.repository

import retrofit2.Response
import retrofit2.http.GET
import ru.vadimdorofeev.mds_practice.entity.ScoreRecord

interface RemoteRecordService {
    companion object {
        const val BASE_URL = "https://my-json-server.typicode.com/izolentiy/mockwebserver/"
    }

    @GET("records")
    suspend fun loadGlobalRecords(): Response<List<ScoreRecord>>
}
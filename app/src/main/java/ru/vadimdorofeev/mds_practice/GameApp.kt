package ru.vadimdorofeev.mds_practice

import android.app.Application
import androidx.room.Room
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import ru.vadimdorofeev.mds_practice.entity.ScoreRecord
import ru.vadimdorofeev.mds_practice.repository.GameDatabase
import ru.vadimdorofeev.mds_practice.repository.RemoteRecordService
import ru.vadimdorofeev.mds_practice.repository.ScoreRecordRepository

class GameApp : Application() {
    val gson: Gson by lazy {
        GsonBuilder()
            .registerTypeAdapter(ScoreRecord::class.java, ScoreRecord.Deserializer())
            .create()
    }
    val database: GameDatabase by lazy {
        Room
            .databaseBuilder(applicationContext, GameDatabase::class.java, "game_db")
            .createFromAsset("local.db")
            .build()
    }
    val service: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(RemoteRecordService.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
    }
    val scoreRecordRepository: ScoreRecordRepository by lazy {
        ScoreRecordRepository(
            database.scoreRecordDAO(),
            service.create(RemoteRecordService::class.java)
        )
    }
}
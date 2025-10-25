package ru.vadimdorofeev.mds_practice.entity

import android.util.Log
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type
import java.util.Date

@Entity("score_record")
data class ScoreRecord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val playerName: String,
    val score: Int = 0,
    val date: Date = Date(System.currentTimeMillis()),
    var isLocal: Boolean = true
) {
    class TypeConverter {
        @androidx.room.TypeConverter
        fun timestampToDate(time: Long?): Date? {
            return time?.let { Date(it) }
        }

        @androidx.room.TypeConverter
        fun dateToTimestamp(date: Date?): Long? {
            return date?.time
        }
    }

    class Deserializer : JsonDeserializer<ScoreRecord> {
        override fun deserialize(
            json: JsonElement?,
            typeOfT: Type?,
            context: JsonDeserializationContext?
        ): ScoreRecord? {
            val data = json?.asJsonObject ?: error("Illegal state null")
            val element = ScoreRecord(
                id = data["id"].asInt,
                playerName = data["name"].asString,
                score = data["score"].asInt,
                date = Date(data["date"].asLong),
                isLocal = false
            )
            Log.i("__TAG", "deserialize: $data")
            return element
        }
    }
}

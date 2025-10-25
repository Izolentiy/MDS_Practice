package ru.vadimdorofeev.mds_practice

import ru.vadimdorofeev.mds_practice.entity.Level
import ru.vadimdorofeev.mds_practice.entity.ScoreRecord
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


val levels = listOf(
    Level(1, "Детский сад", Level.Difficulty.HARD),
    Level(2, "Школа в глубинке", Level.Difficulty.HARD),
    Level(3, "Подворотня Петербурга", Level.Difficulty.EASY),
    Level(4, "Логово смерти", Level.Difficulty.MEDIUM),
    Level(5, "Сходка фанатов к-поп", Level.Difficulty.MEDIUM),
    Level(5, "Столовка в армии", Level.Difficulty.EASY),
)

val leaderboard = listOf(
    ScoreRecord(1, "Уничтожитель сыра 2000", 121, Date(0)),
    ScoreRecord(2, "Рачела", 109, Date(50000)),
    ScoreRecord(3, "Зачем я купил тазик?", 100, Date(100000)),
    ScoreRecord(4, "Левый наушник", 83, Date(150000)),
    ScoreRecord(5, "Комок из пупка", 32, Date(200000)),
    ScoreRecord(6, "Я нуб, помогите", 30, Date(250000)),
    ScoreRecord(7, "Дайте покушать пж", 20, Date(300000)),
)

fun Date.format(pattern: String, locale: Locale): String {
    val simpleDateFormat = SimpleDateFormat(pattern, locale)
    return simpleDateFormat.format(this)
}
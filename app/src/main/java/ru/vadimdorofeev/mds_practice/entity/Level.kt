package ru.vadimdorofeev.mds_practice.entity

data class Level(
    val id: Int,
    val name: String,
    val difficulty: Difficulty
) {
    enum class Difficulty(val text: String) {
        EASY("Легко"), MEDIUM("Средне"), HARD("Сложно")
    }
}
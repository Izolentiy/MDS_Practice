package ru.vadimdorofeev.mds_practice.entity

class Mouse(
    private val name: String = "",
    private var speed: Int = 0
) {
    fun getMouseInfo(): String {
        return "Мышь по имени $name бежит со скоростью $speed"
    }
}
package ru.vadimdorofeev.mds_practice

import org.junit.Test
import ru.vadimdorofeev.mds_practice.entity.Mouse

class MouseTest {
    @Test
    fun `mouse info is correct`() {
        val mouse = Mouse("Том", 72)
        val expectedInfo = "Мышь по имени Том бежит со скоростью 72"
        assert(expectedInfo == mouse.getMouseInfo())
    }
}
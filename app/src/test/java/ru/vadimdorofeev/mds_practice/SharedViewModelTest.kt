package ru.vadimdorofeev.mds_practice

import org.junit.Test
import ru.vadimdorofeev.mds_practice.entity.Level

class SharedViewModelTest {
    private val viewModel = SharedViewModel()

    @Test
    fun `level selection works fine`() {
        val initialLevel = Level(1, "Уровень 1", Level.Difficulty.EASY)
        viewModel.selectLevel(initialLevel)
        assert(initialLevel == viewModel.selectedLevel.value)
    }
}
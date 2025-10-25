package ru.vadimdorofeev.mds_practice.repository

import android.util.Log
import io.mockk.every
import io.mockk.mockkClass
import io.mockk.mockkStatic
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.junit.jupiter.api.BeforeEach
import ru.vadimdorofeev.mds_practice.entity.ScoreRecord

class ScoreRecordRepositoryTest {
    private val service = mockkClass(RemoteRecordService::class)
    private val dao = mockkClass(ScoreRecordDAO::class)
    private val repos = ScoreRecordRepository(dao, service)

    @BeforeEach
    fun setUp() {
        mockkStatic(Log::class)
        every { Log.v(any(), any()) } returns 0
        every { Log.d(any(), any()) } returns 0
        every { Log.i(any(), any()) } returns 0
        every { Log.e(any(), any()) } returns 0
        every { Log.w(any(), any<String>()) } returns 0
    }

    @Test
    fun `when remote call succeeds, return global scores`() = runTest {

    }

}
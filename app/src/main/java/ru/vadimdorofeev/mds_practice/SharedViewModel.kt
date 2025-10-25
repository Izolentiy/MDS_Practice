package ru.vadimdorofeev.mds_practice

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.vadimdorofeev.mds_practice.entity.Level
import ru.vadimdorofeev.mds_practice.entity.ScoreRecord
import ru.vadimdorofeev.mds_practice.repository.ScoreRecordRepository

class SharedViewModel(
    private val scoreRecordRepository: ScoreRecordRepository
) : ViewModel() {

    override fun onCleared() {
        super.onCleared()
    }
    private val _selectedLevel = MutableStateFlow<Level?>(null)
    val selectedLevel get() = _selectedLevel.asStateFlow()

    val localLeaderboard get() = scoreRecordRepository.localLeaderboard()
    val globalLeaderboard get() = scoreRecordRepository.globalLeaderboard()

    fun selectLevel(level: Level) {
        _selectedLevel.value = level
    }

    fun saveLocalRecord(record: ScoreRecord) {
        viewModelScope.launch(Dispatchers.IO) {
            scoreRecordRepository.saveLocalRecord(record)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = this[APPLICATION_KEY] as GameApp
                val repository = application.scoreRecordRepository
                SharedViewModel(repository)
            }
        }
    }
}
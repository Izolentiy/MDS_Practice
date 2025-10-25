package ru.vadimdorofeev.mds_practice.fragments

import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.preference.PreferenceManager
import ru.vadimdorofeev.mds_practice.MainActivity
import ru.vadimdorofeev.mds_practice.R
import ru.vadimdorofeev.mds_practice.SharedViewModel
import ru.vadimdorofeev.mds_practice.entity.Level
import ru.vadimdorofeev.mds_practice.entity.ScoreRecord

class GameFragment : Fragment(R.layout.fragment_game) {
    private val viewModel: SharedViewModel get() = (activity as MainActivity).viewModel
    val selectedLevel get() = viewModel.selectedLevel.value ?: error("null level")

    fun saveRecord(score: Int) {
        val prefs = PreferenceManager.getDefaultSharedPreferences(requireContext())
        val keyName = getString(R.string.pref_key_name)
        val record = ScoreRecord(
            playerName = prefs.getString(keyName, "Никто") ?: "Никто",
            score = score
        )
        viewModel.saveLocalRecord(record)
    }
}
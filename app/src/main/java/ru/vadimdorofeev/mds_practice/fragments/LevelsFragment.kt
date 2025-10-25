package ru.vadimdorofeev.mds_practice.fragments

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ru.vadimdorofeev.mds_practice.GameApp
import ru.vadimdorofeev.mds_practice.MainActivity
import ru.vadimdorofeev.mds_practice.adapters.LevelAdapter
import ru.vadimdorofeev.mds_practice.R
import ru.vadimdorofeev.mds_practice.SharedViewModel
import ru.vadimdorofeev.mds_practice.entity.Level
import ru.vadimdorofeev.mds_practice.levels
import ru.vadimdorofeev.mds_practice.views.GameView

class LevelsFragment : Fragment() {
    private val viewModel: SharedViewModel get() = (activity as MainActivity).viewModel
    private val onItemClick: (level: Level?) -> Unit = { level ->
        viewModel.selectLevel(requireNotNull(level))
        val message = "Выбран уровень: ${viewModel.selectedLevel.value?.name}"
        Toast.makeText(context, message, Toast.LENGTH_LONG).show()

        parentFragmentManager.beginTransaction()
            .replace(R.id.container, GameFragment())
            .addToBackStack("")
            .commit()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_levels, container, false)

        val levelList = view.findViewById<RecyclerView>(R.id.level_list)
        with(levelList) {
            layoutManager = LinearLayoutManager(context)
            adapter = LevelAdapter(levels, onItemClick)
        }
        val toolbar = view.findViewById<Toolbar>(R.id.levels_toolbar)
        toolbar.setNavigationOnClickListener {
            parentFragmentManager.popBackStack()
        }
        toolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_settings -> {
                    parentFragmentManager.beginTransaction()
                        .replace(R.id.container, SettingsFragment())
                        .addToBackStack("")
                        .commit()
                    true
                }
                R.id.action_leaderboards -> {
                    parentFragmentManager.beginTransaction()
                        .replace(R.id.container, LeaderboardFragment())
                        .addToBackStack("")
                        .commit()
                    true
                }
                else -> true
            }
        }

        return view
    }

}
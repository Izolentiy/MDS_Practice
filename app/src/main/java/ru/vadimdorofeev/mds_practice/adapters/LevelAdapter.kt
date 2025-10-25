package ru.vadimdorofeev.mds_practice.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import ru.vadimdorofeev.mds_practice.entity.Level
import ru.vadimdorofeev.mds_practice.R
import ru.vadimdorofeev.mds_practice.SharedViewModel

class LevelAdapter(
    private val levels: List<Level>,
    private val onItemClick: (level: Level?) -> Unit
) : RecyclerView.Adapter<LevelAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater
            .from(parent.context)
            .inflate(R.layout.item_level, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val level = levels[position]
        holder.levelName.text = level.name
        holder.levelDifficulty.text = level.difficulty.text
        holder.containedLevel = level
    }

    override fun getItemCount(): Int = levels.size

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        var containedLevel: Level? = null
        init {
            view.setOnClickListener { onItemClick(containedLevel) }
        }
        val levelName: TextView = view.findViewById(R.id.level_name_label)
        val levelDifficulty: TextView = view.findViewById(R.id.difficulty_label)
    }

}
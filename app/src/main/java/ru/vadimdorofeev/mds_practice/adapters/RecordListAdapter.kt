package ru.vadimdorofeev.mds_practice.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import ru.vadimdorofeev.mds_practice.R
import ru.vadimdorofeev.mds_practice.entity.ScoreRecord
import ru.vadimdorofeev.mds_practice.format
import java.util.Locale

class RecordListAdapter: ListAdapter<ScoreRecord, RecordListAdapter.ViewHolder>(RecordComparator) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater
            .from(parent.context)
            .inflate(R.layout.item_score_record, parent, false)
        return ViewHolder(view)

    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.score.text = item.score.toString()
        holder.nickname.text = item.playerName
        holder.date.text = item.date.format("dd.MM.yyyy", Locale.getDefault())
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nickname: TextView = view.findViewById(R.id.nickname_label)
        val score: TextView = view.findViewById(R.id.score_label)
        val date: TextView = view.findViewById(R.id.date_label)
    }


    object RecordComparator : DiffUtil.ItemCallback<ScoreRecord>() {
        override fun areItemsTheSame(oldItem: ScoreRecord, newItem: ScoreRecord) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: ScoreRecord, newItem: ScoreRecord) =
            oldItem == newItem
    }

}
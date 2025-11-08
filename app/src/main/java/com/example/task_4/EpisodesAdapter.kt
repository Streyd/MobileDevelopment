package com.example.task_4.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.task_4.R
import com.example.task_4.network.Episode

class EpisodesAdapter(
    private val onItemClick: (Episode) -> Unit = {}
) : ListAdapter<Episode, EpisodesAdapter.EpisodeVH>(EpisodeDiff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EpisodeVH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_episode, parent, false)
        return EpisodeVH(v)
    }

    override fun onBindViewHolder(holder: EpisodeVH, position: Int) {
        val item = getItem(position)
        holder.bind(item)
        holder.itemView.setOnClickListener { onItemClick(item) }
    }

    class EpisodeVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val name = itemView.findViewById<TextView>(R.id.tv_episode_name)
        private val code = itemView.findViewById<TextView>(R.id.tv_episode_code)
        private val air = itemView.findViewById<TextView>(R.id.tv_episode_air)

        fun bind(e: Episode) {
            name.text = e.name
            code.text = e.episode
            air.text = e.airDate
        }
    }

    object EpisodeDiff : DiffUtil.ItemCallback<Episode>() {
        override fun areItemsTheSame(oldItem: Episode, newItem: Episode): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Episode, newItem: Episode): Boolean = oldItem == newItem
    }
}

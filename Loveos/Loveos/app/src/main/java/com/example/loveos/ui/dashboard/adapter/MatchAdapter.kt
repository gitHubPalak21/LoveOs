package com.example.loveos.ui.dashboard.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.loveos.databinding.ItemMatchBinding
import com.example.loveos.domain.model.Match

class MatchAdapter(
    private val onMatchClick: (Match) -> Unit
) : ListAdapter<Match, MatchAdapter.MatchViewHolder>(MatchDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MatchViewHolder {
        val binding = ItemMatchBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MatchViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MatchViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class MatchViewHolder(
        private val binding: ItemMatchBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(match: Match) {
            val matchedUser = match.matchedUser
            binding.matchName.text = matchedUser?.name ?: "Unknown"
            binding.matchAge.text = "${matchedUser?.age ?: 0} years old"
            binding.compatibilityScore.text = "${match.compatibilityScore}% match"
            binding.matchLocation.text = matchedUser?.location ?: "Unknown"
            
            // Set compatibility score color based on value
            val scoreColor = when {
                match.compatibilityScore >= 80 -> android.R.color.holo_green_dark
                match.compatibilityScore >= 60 -> android.R.color.holo_orange_dark
                else -> android.R.color.holo_red_dark
            }
            binding.compatibilityScore.setTextColor(
                binding.root.context.getColor(scoreColor)
            )
            
            binding.root.setOnClickListener {
                onMatchClick(match)
            }
        }
    }

    private class MatchDiffCallback : DiffUtil.ItemCallback<Match>() {
        override fun areItemsTheSame(oldItem: Match, newItem: Match): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Match, newItem: Match): Boolean {
            return oldItem == newItem
        }
    }
}

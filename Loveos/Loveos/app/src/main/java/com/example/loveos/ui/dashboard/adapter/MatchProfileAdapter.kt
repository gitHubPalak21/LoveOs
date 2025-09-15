package com.example.loveos.ui.dashboard.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.loveos.databinding.ItemMatchProfileBinding
import com.example.loveos.domain.model.MatchProfile

class MatchProfileAdapter(
    private val onProfileClick: (MatchProfile) -> Unit
) : ListAdapter<MatchProfile, MatchProfileAdapter.MatchProfileViewHolder>(MatchProfileDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MatchProfileViewHolder {
        val binding = ItemMatchProfileBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MatchProfileViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MatchProfileViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class MatchProfileViewHolder(
        private val binding: ItemMatchProfileBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(profile: MatchProfile) {
            binding.nameAge.text = "${profile.name}, ${profile.age}"
            binding.location.text = profile.location
            binding.compatibilityScore.text = "${profile.compatibilityScore}% Match"
            
            // Set profile image using emoji/text as placeholder
            val profileColors = listOf("#E8E4F3", "#D5F4E6", "#FFE5E5", "#E5F3FF", "#FFF5E5", "#F0E5FF")
            val colorIndex = profile.id.hashCode() % profileColors.size
            val color = android.graphics.Color.parseColor(profileColors[colorIndex])
            binding.profileImage.setBackgroundColor(color)
            
            // Show online indicator
            binding.onlineIndicator.visibility = if (profile.isOnline) 
                android.view.View.VISIBLE else android.view.View.GONE

            binding.viewProfileButton.setOnClickListener {
                onProfileClick(profile)
            }
        }
    }

    private class MatchProfileDiffCallback : DiffUtil.ItemCallback<MatchProfile>() {
        override fun areItemsTheSame(oldItem: MatchProfile, newItem: MatchProfile): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: MatchProfile, newItem: MatchProfile): Boolean {
            return oldItem == newItem
        }
    }
}

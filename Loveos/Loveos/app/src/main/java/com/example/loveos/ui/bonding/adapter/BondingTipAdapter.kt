package com.example.loveos.ui.bonding.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.loveos.databinding.ItemBondingTipBinding
import com.example.loveos.domain.model.BondingTip

class BondingTipAdapter : ListAdapter<BondingTip, BondingTipAdapter.BondingTipViewHolder>(BondingTipDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BondingTipViewHolder {
        val binding = ItemBondingTipBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BondingTipViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BondingTipViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class BondingTipViewHolder(
        private val binding: ItemBondingTipBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(bondingTip: BondingTip) {
            binding.tipTitle.text = bondingTip.title
            binding.tipContent.text = bondingTip.content
            binding.tipCategory.text = bondingTip.category
        }
    }

    private class BondingTipDiffCallback : DiffUtil.ItemCallback<BondingTip>() {
        override fun areItemsTheSame(oldItem: BondingTip, newItem: BondingTip): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: BondingTip, newItem: BondingTip): Boolean {
            return oldItem == newItem
        }
    }
}

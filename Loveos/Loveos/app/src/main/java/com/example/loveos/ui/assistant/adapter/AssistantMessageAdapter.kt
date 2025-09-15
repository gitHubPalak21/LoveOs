package com.example.loveos.ui.assistant.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.loveos.databinding.ItemAssistantMessageBinding
import com.example.loveos.domain.model.AssistantMessage

class AssistantMessageAdapter : ListAdapter<AssistantMessage, AssistantMessageAdapter.MessageViewHolder>(MessageDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val binding = ItemAssistantMessageBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MessageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class MessageViewHolder(
        private val binding: ItemAssistantMessageBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(message: AssistantMessage) {
            binding.messageTitle.text = message.question
            binding.messageContent.text = message.answer
            binding.messageCategory.text = message.category
        }
    }

    private class MessageDiffCallback : DiffUtil.ItemCallback<AssistantMessage>() {
        override fun areItemsTheSame(oldItem: AssistantMessage, newItem: AssistantMessage): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: AssistantMessage, newItem: AssistantMessage): Boolean {
            return oldItem == newItem
        }
    }
}

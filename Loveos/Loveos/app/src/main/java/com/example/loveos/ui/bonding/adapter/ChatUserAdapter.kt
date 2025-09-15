package com.example.loveos.ui.bonding.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.loveos.databinding.ItemChatUserBinding
import com.example.loveos.domain.model.ChatUser

class ChatUserAdapter(
    private val onUserClick: (ChatUser) -> Unit
) : ListAdapter<ChatUser, ChatUserAdapter.ChatUserViewHolder>(ChatUserDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatUserViewHolder {
        val binding = ItemChatUserBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ChatUserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChatUserViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ChatUserViewHolder(
        private val binding: ItemChatUserBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(user: ChatUser) {
            binding.userName.text = user.name
            binding.lastMessage.text = user.lastMessage ?: "No messages yet"
            binding.lastMessageTime.text = user.lastMessageTime ?: ""
            
            // Show online status
            binding.onlineIndicator.visibility = if (user.isOnline) 
                android.view.View.VISIBLE else android.view.View.GONE
            
            // Show unread count
            if (user.unreadCount > 0) {
                binding.unreadBadge.visibility = android.view.View.VISIBLE
                binding.unreadCount.text = if (user.unreadCount > 99) "99+" else user.unreadCount.toString()
            } else {
                binding.unreadBadge.visibility = android.view.View.GONE
            }

            binding.root.setOnClickListener {
                onUserClick(user)
            }
        }
    }

    private class ChatUserDiffCallback : DiffUtil.ItemCallback<ChatUser>() {
        override fun areItemsTheSame(oldItem: ChatUser, newItem: ChatUser): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ChatUser, newItem: ChatUser): Boolean {
            return oldItem == newItem
        }
    }
}

package com.example.loveos.ui.bonding

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.loveos.databinding.FragmentChatBinding
import com.example.loveos.ui.bonding.adapter.ChatMessageAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ChatFragment : Fragment() {
    
    private var _binding: FragmentChatBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: ChatViewModel by viewModels()
    private lateinit var messageAdapter: ChatMessageAdapter
    
    private var userId: String = ""
    private var userName: String = ""
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Get arguments
        userId = arguments?.getString("userId") ?: ""
        userName = arguments?.getString("userName") ?: ""
        
        setupUI()
        setupRecyclerView()
        setupObservers()
        setupClickListeners()
        
        viewModel.loadMessages(userId)
    }
    
    private fun setupUI() {
        binding.userName.text = userName
        binding.backButton.setOnClickListener {
            findNavController().navigateUp()
        }
    }
    
    private fun setupRecyclerView() {
        messageAdapter = ChatMessageAdapter()
        
        binding.messagesRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext()).apply {
                stackFromEnd = true
            }
            adapter = messageAdapter
        }
    }
    
    private fun setupObservers() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                updateUI(state)
            }
        }
    }
    
    private fun setupClickListeners() {
        binding.sendButton.setOnClickListener {
            val message = binding.messageInput.text.toString().trim()
            if (message.isNotEmpty()) {
                viewModel.sendMessage(userId, message)
                binding.messageInput.text.clear()
            }
        }
        
        binding.videoCallButton.setOnClickListener {
            startVideoCall()
        }

        binding.voiceCallButton.setOnClickListener {
            android.widget.Toast.makeText(requireContext(), "Voice call feature coming soon!", android.widget.Toast.LENGTH_SHORT).show()
        }

        binding.voiceMessageButton.setOnClickListener {
            android.widget.Toast.makeText(requireContext(), "Voice message recording...", android.widget.Toast.LENGTH_SHORT).show()
        }

        binding.gamesButton.setOnClickListener {
            android.widget.Toast.makeText(requireContext(), "Opening games to play together...", android.widget.Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun updateUI(state: ChatUiState) {
        binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE
        
        if (state.errorMessage != null) {
            android.widget.Toast.makeText(requireContext(), state.errorMessage, android.widget.Toast.LENGTH_SHORT).show()
        }
        
        messageAdapter.submitList(state.messages) {
            if (state.messages.isNotEmpty()) {
                binding.messagesRecyclerView.scrollToPosition(state.messages.size - 1)
            }
        }
    }
    
    private fun startVideoCall() {
        android.widget.Toast.makeText(
            requireContext(),
            "Starting video call with $userName...",
            android.widget.Toast.LENGTH_SHORT
        ).show()
        // TODO: Implement actual video call functionality
    }
    
    private fun startVoiceCall() {
        android.widget.Toast.makeText(
            requireContext(),
            "Starting voice call with $userName...",
            android.widget.Toast.LENGTH_SHORT
        ).show()
        // TODO: Implement actual voice call functionality
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

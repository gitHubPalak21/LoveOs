package com.example.loveos.ui.assistant

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.loveos.databinding.FragmentAssistantBinding
import com.example.loveos.ui.bonding.adapter.ChatMessageAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class AssistantFragment : Fragment() {
    
    private var _binding: FragmentAssistantBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: AssistantViewModel by viewModels()
    private lateinit var messageAdapter: ChatMessageAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAssistantBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupObservers()
        
        viewModel.loadMessages()

        binding.sendButton.setOnClickListener {
            val text = binding.messageInput.text.toString().trim()
            if (text.isNotEmpty()) {
                viewModel.sendMessage(text)
                binding.messageInput.text.clear()
            }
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
    
    private fun updateUI(state: AssistantUiState) {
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
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

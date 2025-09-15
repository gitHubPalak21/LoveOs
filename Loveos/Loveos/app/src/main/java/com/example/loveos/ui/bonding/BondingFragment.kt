package com.example.loveos.ui.bonding

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.loveos.R
import com.example.loveos.databinding.FragmentBondingBinding
import com.example.loveos.ui.bonding.adapter.ChatUserAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class BondingFragment : Fragment() {
    
    private var _binding: FragmentBondingBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: BondingViewModel by viewModels()
    private lateinit var chatUserAdapter: ChatUserAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBondingBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupObservers()
        
        viewModel.loadChatUsers()
    }
    
    private fun setupRecyclerView() {
        chatUserAdapter = ChatUserAdapter { user ->
            // Navigate to individual chat
            val bundle = Bundle().apply {
                putString("userId", user.id)
                putString("userName", user.name)
            }
            findNavController().navigate(R.id.action_bondingFragment_to_chatFragment, bundle)
        }
        
        binding.chatUsersRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = chatUserAdapter
        }
    }
    
    private fun setupObservers() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                updateUI(state)
            }
        }
    }
    
    private fun updateUI(state: BondingUiState) {
        binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE
        
        if (state.errorMessage != null) {
            binding.errorText.text = state.errorMessage
            binding.errorText.visibility = View.VISIBLE
            binding.chatUsersRecyclerView.visibility = View.GONE
        } else {
            binding.errorText.visibility = View.GONE
            binding.chatUsersRecyclerView.visibility = View.VISIBLE
            chatUserAdapter.submitList(state.chatUsers)
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

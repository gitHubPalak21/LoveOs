package com.example.loveos.ui.dashboard

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.loveos.databinding.FragmentDashboardBinding
import com.example.loveos.ui.dashboard.adapter.MatchProfileAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: DashboardViewModel by viewModels()
    private lateinit var matchProfileAdapter: MatchProfileAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupSearchFunctionality()
        setupObservers()
        
        viewModel.loadDashboardData()
    }
    
    private fun setupRecyclerView() {
        matchProfileAdapter = MatchProfileAdapter { profile ->
            android.widget.Toast.makeText(
                requireContext(),
                "Viewing ${profile.name}'s profile...",
                android.widget.Toast.LENGTH_SHORT
            ).show()
        }
        
        binding.matchesRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = matchProfileAdapter
        }
    }

    private fun setupSearchFunctionality() {
        binding.searchInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s?.toString()?.trim() ?: ""
                viewModel.searchProfiles(query)
                
                // Show/hide clear button based on text
                binding.clearSearchButton.visibility = if (query.isNotEmpty()) View.VISIBLE else View.GONE
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        binding.clearSearchButton.setOnClickListener {
            binding.searchInput.text.clear()
            binding.clearSearchButton.visibility = View.GONE
        }
    }
    
    private fun setupObservers() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                updateUI(state)
            }
        }
    }
    
    private fun updateUI(state: DashboardUiState) {
        binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE
        
        // Update compatibility score (simplified for new design)
        val compatibilityScore = 85 // Static for now, can be made dynamic later
        binding.compatibilityScore.text = "$compatibilityScore%"
        
        // Update match profiles (use filtered profiles for search)
        matchProfileAdapter.submitList(state.filteredProfiles)
        
        // Setup button listeners
        binding.exploreInsightsButton.setOnClickListener {
            android.widget.Toast.makeText(requireContext(), "Detailed insights coming soon!", android.widget.Toast.LENGTH_SHORT).show()
        }
        
        binding.revealInsightsButton.setOnClickListener {
            android.widget.Toast.makeText(requireContext(), "Compatibility insights coming soon!", android.widget.Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
package com.example.loveos.ui.games

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.example.loveos.databinding.FragmentGamesBinding
import com.example.loveos.ui.games.adapter.GameAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class GamesFragment : Fragment() {
    
    private var _binding: FragmentGamesBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: GamesViewModel by viewModels()
    private lateinit var gameAdapter: GameAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGamesBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupObservers()
        
        viewModel.loadGames()
    }
    
    private fun setupRecyclerView() {
        gameAdapter = GameAdapter { game ->
            // Open the game URL in browser
            openGameInBrowser(game.gameUrl)
        }
        
        binding.gamesRecyclerView.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = gameAdapter
        }
    }
    
    private fun openGameInBrowser(url: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        } catch (e: Exception) {
            android.widget.Toast.makeText(
                requireContext(),
                "Unable to open game. Please check your internet connection.",
                android.widget.Toast.LENGTH_SHORT
            ).show()
        }
    }
    
    private fun setupObservers() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                updateUI(state)
            }
        }
    }
    
    private fun updateUI(state: GamesUiState) {
        binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE
        
        if (state.errorMessage != null) {
            binding.errorText.text = state.errorMessage
            binding.errorText.visibility = View.VISIBLE
        } else {
            binding.errorText.visibility = View.GONE
        }
        
        gameAdapter.submitList(state.games)
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

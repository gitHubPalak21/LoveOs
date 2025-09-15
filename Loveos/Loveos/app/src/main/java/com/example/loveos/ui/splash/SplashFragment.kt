package com.example.loveos.ui.splash

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.OvershootInterpolator
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.loveos.R
import com.example.loveos.databinding.FragmentSplashBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashFragment : Fragment() {
    
    private var _binding: FragmentSplashBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: SplashViewModel by viewModels()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSplashBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Prepare entrance states
        binding.logo.apply {
            alpha = 0f
            scaleX = 0.85f
            scaleY = 0.85f
        }
        binding.appName.apply { alpha = 0f }
        binding.tagline.apply {
            alpha = 0f
            translationY = 24f
        }

        // Play entrance animations
        binding.logo.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(700)
            .setInterpolator(OvershootInterpolator(1.2f))
            .start()

        binding.appName.animate()
            .alpha(1f)
            .setStartDelay(250)
            .setDuration(500)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .start()

        binding.tagline.animate()
            .alpha(1f)
            .translationY(0f)
            .setStartDelay(450)
            .setDuration(500)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .start()

        // Show splash for ~2 seconds then navigate
        lifecycleScope.launch {
            delay(2000)
            
            viewModel.checkUserStatus()
            
            // Observe navigation state
            viewModel.navigationState.collect { state ->
                when (state) {
                    SplashViewModel.NavigationState.ToOnboarding -> {
                        findNavController().navigate(R.id.action_splash_to_onboarding)
                    }
                    SplashViewModel.NavigationState.ToDashboard -> {
                        findNavController().navigate(R.id.action_splash_to_dashboard)
                    }
                    SplashViewModel.NavigationState.Loading -> {
                        // Stay on splash
                    }
                }
            }
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

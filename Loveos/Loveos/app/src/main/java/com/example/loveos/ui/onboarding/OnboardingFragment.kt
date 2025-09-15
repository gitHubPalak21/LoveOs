package com.example.loveos.ui.onboarding

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.loveos.R
import com.example.loveos.databinding.FragmentOnboardingBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class OnboardingFragment : Fragment() {
    
    private var _binding: FragmentOnboardingBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: OnboardingViewModel by viewModels()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOnboardingBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupObservers()
        setupClickListeners()
    }
    
    private fun setupObservers() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                updateUI(state)
            }
        }
    }
    
    private fun setupClickListeners() {
        binding.nextButton.setOnClickListener {
            viewModel.nextStep()
        }
        
        binding.previousButton.setOnClickListener {
            viewModel.previousStep()
        }
        
        binding.finishButton.setOnClickListener {
            viewModel.completeOnboarding {
                findNavController().navigate(R.id.action_onboarding_to_dashboard)
            }
        }
    }
    
    private fun updateUI(state: OnboardingUiState) {
        binding.stepIndicator.text = "Step ${state.currentStep + 1} of ${state.totalSteps}"
        binding.progressBar.progress = ((state.currentStep + 1) * 100) / state.totalSteps
        
        binding.previousButton.visibility = if (state.currentStep > 0) View.VISIBLE else View.GONE
        binding.nextButton.visibility = if (state.currentStep < state.totalSteps - 1) View.VISIBLE else View.GONE
        binding.finishButton.visibility = if (state.currentStep == state.totalSteps - 1) View.VISIBLE else View.GONE
        
        binding.nextButton.isEnabled = state.canProceed
        binding.finishButton.isEnabled = state.canProceed
        
        // Update step content based on current step
        updateStepContent(state.currentStep)
    }
    
    private fun updateStepContent(step: Int) {
        // Hide all step layouts first
        binding.step1Layout.visibility = View.GONE
        binding.step2Layout.visibility = View.GONE
        binding.step3Layout.visibility = View.GONE
        binding.step4Layout.visibility = View.GONE
        
        // Show current step
        when (step) {
            0 -> {
                binding.step1Layout.visibility = View.VISIBLE
                setupStep1()
            }
            1 -> {
                binding.step2Layout.visibility = View.VISIBLE
                setupStep2()
            }
            2 -> {
                binding.step3Layout.visibility = View.VISIBLE
                setupStep3()
            }
            3 -> {
                binding.step4Layout.visibility = View.VISIBLE
                setupStep4()
            }
        }
    }
    
    private fun setupStep1() {
        // Basic Info Step
        binding.nameInput.setText(viewModel.uiState.value.name)
        binding.ageInput.setText(if (viewModel.uiState.value.age != 0) viewModel.uiState.value.age.toString() else "")
        
        binding.nameInput.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: android.text.Editable?) {
                viewModel.updateName(s.toString())
            }
        })
        
        binding.ageInput.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: android.text.Editable?) {
                viewModel.updateAge(s.toString().toIntOrNull() ?: 0)
            }
        })
        
        // Setup gender radio buttons
        binding.genderRadioGroup.setOnCheckedChangeListener { _, checkedId ->
            val gender = when (checkedId) {
                R.id.radio_male -> "Male"
                R.id.radio_female -> "Female"
                else -> ""
            }
            viewModel.updateGender(gender)
        }
    }
    
    private fun setupStep2() {
        // Cultural Background Step
        binding.culturalRadioGroup.setOnCheckedChangeListener { _, checkedId ->
            val background = when (checkedId) {
                R.id.radio_christian -> "Christian"
                R.id.radio_muslim -> "Muslim"
                R.id.radio_hindu -> "Hindu"
                R.id.radio_other -> "Other"
                else -> ""
            }
            viewModel.updateCulturalBackground(background)
        }
    }
    
    private fun setupStep3() {
        // Relationship Intentions Step
        binding.intentionsRadioGroup.setOnCheckedChangeListener { _, checkedId ->
            val intention = when (checkedId) {
                R.id.radio_marriage -> "Marriage"
                R.id.radio_serious -> "Serious Relationship"
                R.id.radio_casual -> "Casual Dating"
                else -> ""
            }
            viewModel.updateRelationshipIntentions(intention)
        }
    }
    
    private fun setupStep4() {
        // Photo Upload Step
        binding.uploadPhotoButton.setOnClickListener {
            // TODO: Implement photo picker
            viewModel.updateProfilePhotoUrl("placeholder_url")
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

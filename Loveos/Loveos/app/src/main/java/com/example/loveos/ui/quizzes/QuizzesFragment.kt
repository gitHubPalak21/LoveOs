package com.example.loveos.ui.quizzes

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.loveos.databinding.FragmentQuizzesBinding
import com.example.loveos.ui.quizzes.adapter.QuizAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class QuizzesFragment : Fragment() {
    
    private var _binding: FragmentQuizzesBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: QuizzesViewModel by viewModels()
    private lateinit var quizAdapter: QuizAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentQuizzesBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupObservers()
        
        viewModel.loadQuizzes()
    }
    
    private fun setupRecyclerView() {
        quizAdapter = QuizAdapter { quiz ->
            viewModel.startQuiz(quiz)
        }
        
        binding.quizzesRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = quizAdapter
        }
    }
    
    private fun setupObservers() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                updateUI(state)
            }
        }
    }
    
    private fun updateUI(state: QuizzesUiState) {
        binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE
        
        if (state.errorMessage != null) {
            binding.errorText.text = state.errorMessage
            binding.errorText.visibility = View.VISIBLE
        } else {
            binding.errorText.visibility = View.GONE
        }
        
        if (state.currentQuiz != null) {
            showQuizTaking(state)
        } else {
            showQuizList(state)
        }
    }
    
    private fun showQuizList(state: QuizzesUiState) {
        binding.quizListLayout.visibility = View.VISIBLE
        binding.quizTakingLayout.visibility = View.GONE
        
        quizAdapter.submitList(state.quizzes)
    }
    
    private fun showQuizTaking(state: QuizzesUiState) {
        binding.quizListLayout.visibility = View.GONE
        binding.quizTakingLayout.visibility = View.VISIBLE
        
        val quiz = state.currentQuiz!!
        val currentQuestion = quiz.questions[state.currentQuestionIndex]
        
        binding.quizTitle.text = quiz.title
        binding.questionText.text = currentQuestion.text
        binding.questionProgress.text = "${state.currentQuestionIndex + 1} of ${quiz.questions.size}"
        
        // Setup answer options
        binding.answersRadioGroup.removeAllViews()
        currentQuestion.options.forEachIndexed { index, option ->
            val radioButton = android.widget.RadioButton(requireContext())
            radioButton.text = option
            radioButton.id = index
            binding.answersRadioGroup.addView(radioButton)
        }
        
        binding.nextQuestionButton.setOnClickListener {
            val selectedId = binding.answersRadioGroup.checkedRadioButtonId
            if (selectedId != -1) {
                viewModel.selectAnswer(currentQuestion.id, currentQuestion.options[selectedId])
            }
        }
        
        binding.finishQuizButton.setOnClickListener {
            val selectedId = binding.answersRadioGroup.checkedRadioButtonId
            if (selectedId != -1) {
                viewModel.selectAnswer(currentQuestion.id, currentQuestion.options[selectedId])
                viewModel.completeQuiz()
            }
        }
        
        // Show appropriate button
        val isLastQuestion = state.currentQuestionIndex == quiz.questions.size - 1
        binding.nextQuestionButton.visibility = if (isLastQuestion) View.GONE else View.VISIBLE
        binding.finishQuizButton.visibility = if (isLastQuestion) View.VISIBLE else View.GONE
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

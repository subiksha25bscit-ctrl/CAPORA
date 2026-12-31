package com.capora.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.capora.app.data.model.QuizQuestion
import com.capora.app.data.repository.LegalContentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ProgressStats(
    val completedQuizzes: Int = 0,
    val totalQuestionsAnswered: Int = 0,
    val totalCorrectAnswers: Int = 0,
    val bestScorePercentage: Int = 0
) {
    val overallAccuracy: Int
        get() = if (totalQuestionsAnswered > 0) {
            (totalCorrectAnswers * 100) / totalQuestionsAnswered
        } else 0
}

data class QuizUiState(
    val selectedCategory: String = "All Categories",
    val questions: List<QuizQuestion> = LegalContentRepository.quizQuestions,
    val currentIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val isAnswerSubmitted: Boolean = false,
    val score: Int = 0,
    val isFinished: Boolean = false,
    val progressStats: ProgressStats = ProgressStats()
) {
    val currentQuestion: QuizQuestion?
        get() = questions.getOrNull(currentIndex)
}

class QuizViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    fun startQuiz(category: String = "All Categories") {
        val filtered = if (category == "All Categories") {
            LegalContentRepository.quizQuestions
        } else {
            LegalContentRepository.quizQuestions.filter { it.category == category }
        }.ifEmpty { LegalContentRepository.quizQuestions }

        val currentStats = _uiState.value.progressStats
        _uiState.value = QuizUiState(
            selectedCategory = category,
            questions = filtered,
            progressStats = currentStats
        )
    }

    fun selectOption(index: Int) {
        if (_uiState.value.isAnswerSubmitted) return
        _uiState.update { it.copy(selectedOptionIndex = index) }
    }

    fun submitAnswer() {
        val state = _uiState.value
        val selected = state.selectedOptionIndex ?: return
        val current = state.currentQuestion ?: return
        if (state.isAnswerSubmitted) return

        val isCorrect = selected == current.correctOptionIndex
        _uiState.update {
            it.copy(
                isAnswerSubmitted = true,
                score = if (isCorrect) it.score + 1 else it.score
            )
        }
    }

    fun submitOnTimeout() {
        val state = _uiState.value
        val current = state.currentQuestion ?: return
        if (state.isAnswerSubmitted) return

        val isCorrect = state.selectedOptionIndex == current.correctOptionIndex
        _uiState.update {
            it.copy(
                isAnswerSubmitted = true,
                score = if (isCorrect) it.score + 1 else it.score
            )
        }
    }

    fun nextQuestion() {
        val state = _uiState.value
        if (state.currentIndex + 1 >= state.questions.size) {
            val totalQs = state.questions.size
            val quizPct = if (totalQs > 0) (state.score * 100) / totalQs else 0
            val updatedStats = state.progressStats.copy(
                completedQuizzes = state.progressStats.completedQuizzes + 1,
                totalQuestionsAnswered = state.progressStats.totalQuestionsAnswered + totalQs,
                totalCorrectAnswers = state.progressStats.totalCorrectAnswers + state.score,
                bestScorePercentage = maxOf(state.progressStats.bestScorePercentage, quizPct)
            )
            _uiState.update {
                it.copy(
                    isFinished = true,
                    progressStats = updatedStats
                )
            }
        } else {
            _uiState.update {
                it.copy(
                    currentIndex = it.currentIndex + 1,
                    selectedOptionIndex = null,
                    isAnswerSubmitted = false
                )
            }
        }
    }

    fun restartQuiz() {
        startQuiz(_uiState.value.selectedCategory)
    }
}

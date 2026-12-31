package com.capora.app

import com.capora.app.ui.viewmodel.QuizViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizViewModelTest {

    @Test
    fun startQuiz_filtersByCategory() {
        val viewModel = QuizViewModel()
        viewModel.startQuiz("Cyber Safety")
        val state = viewModel.uiState.value
        assertEquals("Cyber Safety", state.selectedCategory)
        assertTrue(state.questions.all { it.category == "Cyber Safety" })
    }

    @Test
    fun submitAnswer_incrementsScoreOnceForCorrectOption() {
        val viewModel = QuizViewModel()
        viewModel.startQuiz("Indian Constitution")
        val correctIndex = viewModel.uiState.value.currentQuestion!!.correctOptionIndex

        viewModel.selectOption(correctIndex)
        viewModel.submitAnswer()
        viewModel.submitAnswer() // Should not double-count

        assertEquals(1, viewModel.uiState.value.score)
        assertTrue(viewModel.uiState.value.isAnswerSubmitted)
    }

    @Test
    fun submitOnTimeout_revealsAnswerEvenWithoutSelection() {
        val viewModel = QuizViewModel()
        viewModel.startQuiz("Child Rights")

        viewModel.submitOnTimeout()

        assertTrue(viewModel.uiState.value.isAnswerSubmitted)
        assertEquals(0, viewModel.uiState.value.score)
    }

    @Test
    fun nextQuestion_updatesProgressStatsOnFinish() {
        val viewModel = QuizViewModel()
        viewModel.startQuiz("Fundamental Rights")
        val correctIndex = viewModel.uiState.value.currentQuestion!!.correctOptionIndex

        viewModel.selectOption(correctIndex)
        viewModel.submitAnswer()
        viewModel.nextQuestion()

        val finished = viewModel.uiState.value
        assertTrue(finished.isFinished)
        assertEquals(1, finished.progressStats.completedQuizzes)
        assertEquals(1, finished.progressStats.totalCorrectAnswers)
        assertEquals(100, finished.progressStats.bestScorePercentage)

        viewModel.restartQuiz()
        val restarted = viewModel.uiState.value
        assertFalse(restarted.isFinished)
        assertEquals(0, restarted.score)
        assertEquals(1, restarted.progressStats.completedQuizzes)
    }
}

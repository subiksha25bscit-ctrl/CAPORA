package com.capora.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import com.capora.app.ui.theme.CorrectGreen
import com.capora.app.ui.theme.CorrectGreenSoft
import com.capora.app.ui.theme.GoldSecondary
import com.capora.app.ui.theme.IncorrectRed
import com.capora.app.ui.theme.IncorrectRedSoft
import com.capora.app.ui.theme.NavyPrimary
import com.capora.app.ui.viewmodel.QuizUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    uiState: QuizUiState,
    onSelectOption: (Int) -> Unit,
    onSubmitAnswer: () -> Unit,
    onTimeout: () -> Unit = onSubmitAnswer,
    onNextQuestion: () -> Unit,
    onBack: () -> Unit
) {
    val question = uiState.currentQuestion ?: return
    val progress = (uiState.currentIndex + 1).toFloat() / uiState.questions.size.toFloat()
    val optionLabels = listOf("A", "B", "C", "D")
    val totalSeconds = 30
    var timerEnabled by remember { mutableStateOf(false) }
    var timeLeft by remember(uiState.currentIndex, timerEnabled) { mutableIntStateOf(totalSeconds) }

    LaunchedEffect(uiState.currentIndex, timerEnabled, uiState.isAnswerSubmitted) {
        if (timerEnabled && !uiState.isAnswerSubmitted) {
            timeLeft = totalSeconds
            while (timeLeft > 0) {
                delay(1000L)
                timeLeft--
            }
            onTimeout()
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Question ${uiState.currentIndex + 1} of ${uiState.questions.size}",
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = GoldSecondary.copy(alpha = 0.2f),
                        modifier = Modifier.padding(end = 16.dp)
                    ) {
                        Text(
                            text = "Score: ${uiState.score}",
                            style = MaterialTheme.typography.labelMedium,
                            color = NavyPrimary,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = NavyPrimary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                strokeCap = StrokeCap.Round
            )

            // Optional Countdown Timer Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilterChip(
                    selected = timerEnabled,
                    onClick = { timerEnabled = !timerEnabled },
                    label = { Text(if (timerEnabled) "Timer: On" else "Timer: Off") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Timer,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                )
                if (timerEnabled) {
                    val isLowTime = timeLeft <= 5
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (isLowTime) IncorrectRedSoft else NavyPrimary.copy(alpha = 0.08f)
                    ) {
                        Text(
                            text = "${timeLeft}s left",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isLowTime) IncorrectRed else NavyPrimary,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Elevated Question Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = NavyPrimary.copy(alpha = 0.08f)
                    ) {
                        Text(
                            text = question.category,
                            style = MaterialTheme.typography.labelMedium,
                            color = NavyPrimary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = question.question,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            question.options.forEachIndexed { index, option ->
                val isSelected = uiState.selectedOptionIndex == index
                val isCorrectOption = index == question.correctOptionIndex
                val showCorrect = uiState.isAnswerSubmitted && isCorrectOption
                val showIncorrect = uiState.isAnswerSubmitted && isSelected && !isCorrectOption

                val borderColor = when {
                    showCorrect -> CorrectGreen
                    showIncorrect -> IncorrectRed
                    isSelected -> NavyPrimary
                    else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)
                }
                val bgColor = when {
                    showCorrect -> CorrectGreenSoft
                    showIncorrect -> IncorrectRedSoft
                    isSelected -> NavyPrimary.copy(alpha = 0.06f)
                    else -> MaterialTheme.colorScheme.surface
                }
                val badgeBg = when {
                    showCorrect -> CorrectGreen
                    showIncorrect -> IncorrectRed
                    isSelected -> NavyPrimary
                    else -> MaterialTheme.colorScheme.surfaceVariant
                }
                val badgeText = if (showCorrect || showIncorrect || isSelected) {
                    Color.White
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                }

                Surface(
                    onClick = { onSelectOption(index) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(
                        width = if (isSelected || showCorrect || showIncorrect) 2.dp else 1.dp,
                        color = borderColor
                    ),
                    color = bgColor
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(badgeBg),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = optionLabels.getOrElse(index) { "${index + 1}" },
                                style = MaterialTheme.typography.labelLarge,
                                color = badgeText
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = option,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        if (showCorrect) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Correct",
                                tint = CorrectGreen
                            )
                        } else if (showIncorrect) {
                            Icon(
                                imageVector = Icons.Default.Cancel,
                                contentDescription = "Incorrect",
                                tint = IncorrectRed
                            )
                        }
                    }
                }
            }

            if (uiState.isAnswerSubmitted) {
                val answeredCorrectly = uiState.selectedOptionIndex == question.correctOptionIndex
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (answeredCorrectly) CorrectGreenSoft else IncorrectRedSoft
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = if (answeredCorrectly) Icons.Default.CheckCircle else Icons.Default.Cancel,
                            contentDescription = null,
                            tint = if (answeredCorrectly) CorrectGreen else IncorrectRed,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (answeredCorrectly) "Correct Answer!" else "Incorrect Answer",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = if (answeredCorrectly) CorrectGreen else IncorrectRed
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = question.explanation,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            if (!uiState.isAnswerSubmitted) {
                Button(
                    onClick = onSubmitAnswer,
                    enabled = uiState.selectedOptionIndex != null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NavyPrimary,
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = "Submit Answer",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            } else {
                Button(
                    onClick = onNextQuestion,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NavyPrimary,
                        contentColor = Color.White
                    )
                ) {
                    val isLast = uiState.currentIndex + 1 == uiState.questions.size
                    Text(
                        text = if (isLast) "View Results" else "Next Question",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

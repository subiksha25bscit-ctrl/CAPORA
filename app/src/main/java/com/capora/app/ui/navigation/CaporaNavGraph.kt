package com.capora.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.capora.app.ui.screens.HomeScreen
import com.capora.app.ui.screens.LegalAwarenessScreen
import com.capora.app.ui.screens.LoginScreen
import com.capora.app.ui.screens.ProfileScreen
import com.capora.app.ui.screens.QuizCategoriesScreen
import com.capora.app.ui.screens.QuizScreen
import com.capora.app.ui.screens.RegisterScreen
import com.capora.app.ui.screens.ResultsScreen
import com.capora.app.ui.screens.SplashScreen
import com.capora.app.ui.screens.WelcomeScreen
import com.capora.app.ui.viewmodel.QuizViewModel

@Composable
fun CaporaNavGraph(
    quizViewModel: QuizViewModel = viewModel()
) {
    val navController = rememberNavController()
    val quizState by quizViewModel.uiState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onSplashFinished = {
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onGetStarted = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onExploreAwareness = { navController.navigate(Screen.LegalAwareness.route) },
                onStartQuiz = {
                    navController.navigate(Screen.QuizCategories.route)
                },
                onOpenProfile = {
                    navController.navigate(Screen.Profile.route)
                },
                progressStats = quizState.progressStats
            )
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                progressStats = quizState.progressStats,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.QuizCategories.route) {
            QuizCategoriesScreen(
                onSelectCategory = { category ->
                    quizViewModel.startQuiz(category)
                    navController.navigate(Screen.Quiz.route)
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.LegalAwareness.route) {
            LegalAwarenessScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Quiz.route) {
            QuizScreen(
                uiState = quizState,
                onSelectOption = quizViewModel::selectOption,
                onSubmitAnswer = quizViewModel::submitAnswer,
                onTimeout = quizViewModel::submitOnTimeout,
                onNextQuestion = {
                    quizViewModel.nextQuestion()
                    if (quizViewModel.uiState.value.isFinished) {
                        navController.navigate(Screen.Results.route) {
                            popUpTo(Screen.Quiz.route) { inclusive = true }
                        }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Results.route) {
            ResultsScreen(
                score = quizState.score,
                totalQuestions = quizState.questions.size,
                onRetakeQuiz = {
                    quizViewModel.restartQuiz()
                    navController.navigate(Screen.Quiz.route) {
                        popUpTo(Screen.Results.route) { inclusive = true }
                    }
                },
                onBackToHome = {
                    navController.popBackStack(Screen.Home.route, inclusive = false)
                }
            )
        }
    }
}

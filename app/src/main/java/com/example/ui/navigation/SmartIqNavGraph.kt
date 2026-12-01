package com.example.ui.navigation

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.model.TestMode
import com.example.ui.i18n.AppStrings
import com.example.ui.screens.CustomTestBuilderSheet
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ResultScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.StatsScreen
import com.example.ui.screens.TestSessionScreen
import com.example.ui.viewmodel.AppViewModel
import com.example.ui.viewmodel.ResultViewModel
import com.example.ui.viewmodel.TestSessionViewModel

object Routes {
    const val HOME = "home"
    const val PRACTICE = "practice"
    const val STATS = "stats"
    const val PROFILE = "profile"
    const val TEST_SESSION = "test_session"
    const val RESULT = "result"
    const val RESULT_ARG = "attemptId"
    const val RESULT_PATTERN = "$RESULT/{$RESULT_ARG}"
    const val SETTINGS = "settings"
}

private data class BottomTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

@Composable
fun SmartIqApp(
    appViewModel: AppViewModel,
    testSessionViewModel: TestSessionViewModel,
    resultViewModel: ResultViewModel
) {
    val settings by appViewModel.settings.collectAsStateWithLifecycle()
    val dashboardState by appViewModel.dashboardState.collectAsStateWithLifecycle()
    val strings = remember(settings.language) { AppStrings(settings.language) }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val snackbarHostState = remember { SnackbarHostState() }
    var showCustomBuilder by remember { mutableStateOf(false) }
    var lastUnlockedIds by remember { mutableStateOf<List<String>>(emptyList()) }

    LaunchedEffect(dashboardState.errorMessage) {
        dashboardState.errorMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            appViewModel.clearError()
        }
    }

    if (showCustomBuilder) {
        CustomTestBuilderSheet(
            strings = strings,
            onDismiss = { showCustomBuilder = false },
            onStartCustomTest = { request ->
                showCustomBuilder = false
                appViewModel.startNewSession(
                    mode = TestMode.CUSTOM,
                    customRequest = request,
                    onReady = { navController.navigate(Routes.TEST_SESSION) }
                )
            }
        )
    }

    val topLevelTabs = remember(strings.lang) {
        listOf(
            BottomTab(Routes.HOME, strings.navHome, Icons.Filled.Home, Icons.Outlined.Home, "tab_home"),
            BottomTab(Routes.PRACTICE, strings.navPractice, Icons.Filled.School, Icons.Outlined.School, "tab_practice"),
            BottomTab(Routes.STATS, strings.navStats, Icons.Filled.BarChart, Icons.Outlined.BarChart, "tab_stats"),
            BottomTab(Routes.PROFILE, strings.navProfile, Icons.Filled.Person, Icons.Outlined.Person, "tab_profile")
        )
    }
    val showTopLevelNav = currentRoute in topLevelTabs.map { it.route }

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Row(modifier = Modifier.fillMaxSize()) {
            if (showTopLevelNav && useNavRail) {
                NavigationRail(
                    containerColor = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)
                ) {
                    topLevelTabs.forEach { tab ->
                        val selected = currentRoute == tab.route
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigateTopLevel(tab.route) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = tab.label
                                )
                            },
                            label = { Text(tab.label, maxLines = 1) },
                            modifier = Modifier.testTag(tab.testTag)
                        )
                    }
                }
            }

            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                snackbarHost = { SnackbarHost(snackbarHostState) },
                contentWindowInsets = if (showTopLevelNav) WindowInsets.statusBars else WindowInsets(0, 0, 0, 0),
                bottomBar = {
                    if (showTopLevelNav && !useNavRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            topLevelTabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(tab.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = { Text(tab.label, maxLines = 1) },
                                    modifier = Modifier.testTag(tab.testTag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = Routes.HOME,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    composable(Routes.HOME) {
                        HomeScreen(
                            state = dashboardState,
                            strings = strings,
                            onStartMode = { mode ->
                                appViewModel.startNewSession(mode = mode) {
                                    navController.navigate(Routes.TEST_SESSION)
                                }
                            },
                            onResumeSession = {
                                navController.navigate(Routes.TEST_SESSION)
                            },
                            onDiscardSession = {
                                appViewModel.discardActiveSession()
                            },
                            onOpenCustomBuilder = { showCustomBuilder = true },
                            onOpenSettings = { navController.navigate(Routes.SETTINGS) }
                        )
                    }

                    composable(Routes.PRACTICE) {
                        PracticeScreen(
                            state = dashboardState,
                            strings = strings,
                            onPracticeTopic = { topic ->
                                appViewModel.startNewSession(
                                    mode = TestMode.TOPIC_PRACTICE,
                                    topic = topic
                                ) {
                                    navController.navigate(Routes.TEST_SESSION)
                                }
                            },
                            onPracticeDifficulty = { difficulty ->
                                appViewModel.startNewSession(
                                    mode = TestMode.DIFFICULTY_PRACTICE,
                                    difficulty = difficulty
                                ) {
                                    navController.navigate(Routes.TEST_SESSION)
                                }
                            },
                            onStartRandomBank = {
                                appViewModel.startNewSession(mode = TestMode.RANDOM_BANK) {
                                    navController.navigate(Routes.TEST_SESSION)
                                }
                            },
                            onOpenCustomBuilder = { showCustomBuilder = true }
                        )
                    }

                    composable(Routes.STATS) {
                        StatsScreen(
                            state = dashboardState,
                            strings = strings,
                            onOpenAttemptDetail = { attemptId ->
                                lastUnlockedIds = emptyList()
                                navController.navigate("${Routes.RESULT}/$attemptId")
                            },
                            onStartQuickTest = {
                                appViewModel.startNewSession(mode = TestMode.QUICK) {
                                    navController.navigate(Routes.TEST_SESSION)
                                }
                            }
                        )
                    }

                    composable(Routes.PROFILE) {
                        ProfileScreen(
                            state = dashboardState,
                            strings = strings,
                            onUpdateProfile = { name, avatar, goal ->
                                appViewModel.updateProfile(name, avatar, goal)
                            },
                            onOpenSettings = { navController.navigate(Routes.SETTINGS) }
                        )
                    }

                    composable(Routes.TEST_SESSION) {
                        TestSessionScreen(
                            viewModel = testSessionViewModel,
                            aiTutorViewModel = resultViewModel,
                            settings = settings,
                            strings = strings,
                            onCompleted = { attemptId, unlockedIds ->
                                lastUnlockedIds = unlockedIds
                                navController.navigate("${Routes.RESULT}/$attemptId") {
                                    popUpTo(Routes.TEST_SESSION) { inclusive = true }
                                }
                            },
                            onExitPaused = {
                                navController.popBackStack()
                            }
                        )
                    }

                    composable(
                        route = Routes.RESULT_PATTERN,
                        arguments = listOf(navArgument(Routes.RESULT_ARG) { type = NavType.LongType })
                    ) { backStackEntry ->
                        val attemptId = backStackEntry.arguments?.getLong(Routes.RESULT_ARG) ?: -1L
                        val unlockedBadges = remember(dashboardState.achievements, lastUnlockedIds) {
                            dashboardState.achievements.filter { it.id in lastUnlockedIds }
                        }
                        ResultScreen(
                            attemptId = attemptId,
                            newlyUnlockedBadges = unlockedBadges,
                            viewModel = resultViewModel,
                            strings = strings,
                            onBack = { navController.popBackStack() },
                            onGoHome = {
                                navController.navigate(Routes.HOME) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        inclusive = false
                                    }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }

                    composable(Routes.SETTINGS) {
                        SettingsScreen(
                            settings = settings,
                            strings = strings,
                            onSetThemeMode = appViewModel::setThemeMode,
                            onSetLanguage = appViewModel::setLanguage,
                            onSetFontScale = appViewModel::setFontScale,
                            onSetOneHandedMode = appViewModel::setOneHandedMode,
                            onSetSoundEnabled = appViewModel::setSoundEnabled,
                            onSetVibrationEnabled = appViewModel::setVibrationEnabled,
                            onSetShowTimerWarning = appViewModel::setShowTimerWarning,
                            onSetNotificationsEnabled = appViewModel::setNotificationsEnabled,
                            onResetProgress = appViewModel::resetAllProgress,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}

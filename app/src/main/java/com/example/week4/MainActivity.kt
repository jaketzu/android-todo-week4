package com.example.week4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.week4.navigation.ROUTE_CALENDAR
import com.example.week4.navigation.ROUTE_HOME
import com.example.week4.navigation.ROUTE_SETTINGS
import com.example.week4.ui.components.ErrorDialog
import com.example.week4.ui.components.TaskDialog
import com.example.week4.ui.screens.CalendarScreen
import com.example.week4.ui.screens.HomeScreen
import com.example.week4.ui.screens.SettingsScreen
import com.example.week4.ui.theme.Week4Theme
import com.example.week4.viewmodel.TaskViewModel
import java.text.SimpleDateFormat
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()

            val taskViewModel: TaskViewModel = viewModel()
            val uiState by taskViewModel.uiState.collectAsState()

            var isDarkTheme by rememberSaveable { mutableStateOf(true) }

            val formatter = SimpleDateFormat("d.M.yyyy", Locale.UK)

            Week4Theme(darkTheme = isDarkTheme) {
                Scaffold(
                    modifier = Modifier
                        .windowInsetsPadding(WindowInsets.safeDrawing)
                        .fillMaxSize(),
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = ROUTE_HOME,
                        modifier = Modifier.consumeWindowInsets(innerPadding)
                    ) {
                        composable(route = ROUTE_HOME) {
                            HomeScreen(
                                tasks = uiState.visibleTasks,
                                onNavigateCalendar = { navController.navigate(ROUTE_CALENDAR) },
                                onNavigateSettings = { navController.navigate(ROUTE_SETTINGS) },
                                formatter = formatter,
                                onPressAdd = { taskViewModel.openAddDialog() },
                                onPressFilter = { taskViewModel.updateFilter() },
                                onPressSort = { taskViewModel.updateSortType() },
                                onSelectTask = { task -> taskViewModel.selectTask(task) },
                                onRemoveTask = { id -> taskViewModel.removeTask(id) },
                                onToggleTask = { id -> taskViewModel.toggleDone(id) }
                            )
                        }

                        composable(route = ROUTE_CALENDAR) {
                            CalendarScreen(
                                tasks = uiState.tasks,
                                onGoBack = { navController.popBackStack() },
                                formatter = formatter,
                                onSelectTask = { task -> taskViewModel.selectTask(task) },
                                onToggleTask = { id -> taskViewModel.toggleDone(id) },
                                onRemoveTask = { id -> taskViewModel.removeTask(id) }
                            )
                        }

                        composable(route = ROUTE_SETTINGS) {
                            SettingsScreen(
                                onGoBack = { navController.popBackStack() },
                                isDarkTheme = isDarkTheme,
                                onToggleTheme = { isDarkTheme = !isDarkTheme })
                        }
                    }

                    if (uiState.addTaskFlag) {
                        TaskDialog(
                            task = null,
                            onConfirm = { editTask -> taskViewModel.addTask(editTask) },
                            onClose = { taskViewModel.closeAddDialog() })
                    }

                    if (uiState.selectedTask != null) {
                        TaskDialog(
                            task = uiState.selectedTask!!,
                            onConfirm = { task -> taskViewModel.updateTask(task) },
                            onClose = { taskViewModel.closeEditTaskDialog() }
                        )
                    }

                    if (uiState.error != null) {
                        ErrorDialog(
                            error = uiState.error!!,
                            onClose = { taskViewModel.closeError() })
                    }
                }
            }
        }
    }
}


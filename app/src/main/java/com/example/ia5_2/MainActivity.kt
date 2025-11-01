package com.example.ia5_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.ia5_2.ui.theme.Ia5_2Theme

sealed class Routes(val route: String, val label: String, val icon: ImageVector) {
    object Notes : Routes("notes", "Notes", Icons.Default.Edit)
    object Tasks : Routes("tasks", "Tasks", Icons.Default.Check)
    object Calendar : Routes("calendar", "Calendar", Icons.Default.DateRange)
}

class NotesViewModel : ViewModel() {
    var notes = mutableStateListOf("Go to super88 and buy meat", "Organize the recipe")
        private set
    fun addNote(note: String) {
        if (note.isNotBlank()) notes.add(note)
    }
}

class TasksViewModel : ViewModel() {
    var tasks = mutableStateListOf(
        TaskItem("Review for MA539 midterm"),
        TaskItem("CS460 problem set")
    )
        private set
    fun toggleTask(task: TaskItem) {
        task.completed.value = !task.completed.value
    }
}

data class TaskItem(val text: String, val completed: MutableState<Boolean> = mutableStateOf(false))

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ia5_2Theme {
                MyDailyHubApp()
            }
        }
    }
}

@Composable
fun MyDailyHubApp() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = { BottomNavBar(navController) }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.Notes.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Routes.Notes.route) {
                val vm: NotesViewModel = viewModel()
                NotesScreen(vm)
            }
            composable(Routes.Tasks.route) {
                val vm: TasksViewModel = viewModel()
                TasksScreen(vm)
            }
            composable(Routes.Calendar.route) {
                CalendarScreen()
            }
        }
    }
}

@Composable
fun BottomNavBar(navController: NavController) {
    val items = listOf(Routes.Notes, Routes.Tasks, Routes.Calendar)
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route

    NavigationBar {
        items.forEach { screen ->
            NavigationBarItem(
                icon = { Icon(screen.icon, contentDescription = screen.label) },
                label = { Text(screen.label) },
                selected = currentDestination == screen.route,
                onClick = {
                    navController.navigate(screen.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}

@Composable
fun NotesScreen(vm: NotesViewModel) {
    var newNote by remember { mutableStateOf("") }
    Column(Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = newNote,
            onValueChange = { newNote = it },
            label = { Text("Add Note") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                vm.addNote(newNote)
                newNote = ""
            },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Save")
        }
        LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
            items(vm.notes) { note ->
                Text(text = "• $note", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Composable
fun TasksScreen(vm: TasksViewModel) {
    LazyColumn(Modifier.padding(16.dp)) {
        items(vm.tasks) { task ->
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(task.text)
                Checkbox(
                    checked = task.completed.value,
                    onCheckedChange = { vm.toggleTask(task) }
                )
            }
        }
    }
}

@Composable
fun CalendarScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        Text("Calendar wait for update", style = MaterialTheme.typography.titleMedium)
    }
}
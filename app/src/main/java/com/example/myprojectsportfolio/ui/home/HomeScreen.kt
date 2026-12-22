package com.example.myprojectsportfolio.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myprojectsportfolio.data.Project
import com.example.myprojectsportfolio.ui.components.ProjectCard

@Composable
fun HomeScreen(
    onProjectClick: (Project) -> Unit,
    modifier: Modifier = Modifier
) {
    val projects = listOf(
        Project("Lemonade", "A simple lemonade making app", "lemonade"),
        Project("Dice Roller", "Roll a dice and see the result", "diceroller"),
        Project("Task Manager", "A task management screen", "taskmanager"),
        Project("Compose Quadrant", "Learn Compose basics with quadrants", "quadrant"),
        Project("Products App", "Browse and view products", "products"),
        Project("Practice Compose Basics", "Practice basic Compose layouts", "practicebasics")
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "My Projects Portfolio",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(projects) { project ->
                ProjectCard(
                    project = project,
                    onOpen = { onProjectClick(project) }
                )
            }
        }
    }
}

package com.example.myprojectsportfolio

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.ui.platform.LocalContext
@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "My Projects",
            fontSize = 28.sp
        )

        Text(
            text = "My Android Development Portfolio"
        )
        val projects = listOf(
            "Lemonade" to "com.example.lemonade",
            "Dice" to "com.example.diceroller",
            "Article" to "com.example.practicecomposebasics",
            "Task Manager" to "com.example.taskmanager",
            "Compose Quadrant" to "com.example.composequadrant",
            "Product App" to "com.example.productsapp"
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2)
        ) {
            items(projects) { project -> ProjectCard(
                    projectName = project.first,
                    description = "Android Project",
                    onClick = {
                        val intent = context.packageManager
                            .getLaunchIntentForPackage(project.second)

                        if (intent != null) {
                            context.startActivity(intent)
                        } else {
                            Toast.makeText(
                                context,
                                "App not found!",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                    }
                )
            }
        }
            }
        }

@Composable
fun ProjectCard(
    projectName: String,
    description: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .padding(8.dp)
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(
                text = projectName,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = description,
                fontSize = 14.sp
            )
        }
    }
}



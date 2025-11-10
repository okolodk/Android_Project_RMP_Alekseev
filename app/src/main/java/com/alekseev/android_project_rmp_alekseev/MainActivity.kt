package com.alekseev.android_project_rmp_alekseev

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.alekseev.android_project_rmp_alekseev.ui.theme.Android_Project_RMP_AlekseevTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Android_Project_RMP_AlekseevTheme {
                TodoScreen()
            }
        }
    }
}

@Composable
fun TodoScreen() {
    var tasks by remember { mutableStateOf(listOf<String>()) }
    var newTask by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Задачи на день.",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TextField(
                value = newTask,
                onValueChange = { newTask = it },
                label = { Text("Задача") },
                modifier = Modifier.weight(1f)
            )

            Button(
                onClick = {
                    if (newTask.isNotBlank()) {
                        tasks = tasks + newTask.trim()
                        newTask = ""
                    }
                }
            ) {
                Text("Добавить")
            }
        }


        for (index in tasks.indices) {
            val task = tasks[index]

            Text(
                text = "${index + 1}. $task",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .clickable {
                        val newList = tasks.toMutableList()
                        newList.removeAt(index)
                        tasks = newList
                    },
            )
        }
        if (tasks.isEmpty()) {
            Text(
                text = "Пока нет задач.",
                modifier = Modifier.padding(top = 32.dp)
            )
        }
    }
}
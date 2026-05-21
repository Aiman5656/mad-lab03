package com.example.statelab

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TodoScreen() {
    // Using mutableStateListOf so Compose tracks internal changes of the list
    val todoItems = remember { mutableStateListOf<String>() }

    // State Hoisting: Parent container manages the data and state transitions
    TodoList(
        items = todoItems,
        onAdd = { newItem -> todoItems.add(newItem) },
        onRemove = { itemToRemove -> todoItems.remove(itemToRemove) }
    )
}

@Composable
fun TodoList(
    items: List<String>,
    onAdd: (String) -> Unit,
    onRemove: (String) -> Unit
) {
    var textInput by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = textInput,
                onValueChange = { textInput = it },
                label = { Text("New Task") },
                modifier = Modifier.weight(1f)
            )
            Button(
                onClick = {
                    if (textInput.isNotBlank()) {
                        onAdd(textInput)
                        textInput = "" // Clear input after adding
                    }
                }
            ) {
                Text("Add")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (items.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxWidth().height(100.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("No tasks yet. Add some above!")
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items.forEach { item ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = item)
                        IconButton(onClick = { onRemove(item) }) {
                            Text("✕") // Simple delete mark
                        }
                    }
                }
            }
        }
    }
}
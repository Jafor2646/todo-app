package com.example.todo.ui

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.todo.data.Todo

@Composable
fun TodoItem(todo: Todo, onDelete: (Todo) -> Unit, onToggle: (Todo) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(5.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = todo.isDone,
                onCheckedChange = { isChecked ->
                    Log.d("TodoItem", "Checkbox clicked - id=${todo.id}, old=${todo.isDone}, new=$isChecked")
                    val updatedTodo = todo.copy(isDone = isChecked)
                    Log.d("TodoItem", "Created copy - id=${updatedTodo.id}, isDone=${updatedTodo.isDone}")
                    onToggle(updatedTodo)
                }
            )
            Text(
                text = todo.title,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 8.dp),
                style = if (todo.isDone)
                    MaterialTheme.typography.bodyLarge.copy(textDecoration = TextDecoration.LineThrough)
                else
                    MaterialTheme.typography.bodyLarge
            )
            IconButton(
                onClick = { onDelete(todo) }
            ) {
                Icon(Icons.Default.Delete, contentDescription = "Delete")
            }
        }
    }
}
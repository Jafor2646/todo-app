package com.example.todo.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todo.data.Todo
import com.example.todo.data.TodoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TodoViewModel(private val repository: TodoRepository): ViewModel() {
    val todos: StateFlow<List<Todo>> = repository.allTodos.map {
        it.sortedByDescending { todo ->  todo.id }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addTodo(title: String) = viewModelScope.launch {
        repository.addTodo(Todo(title = title))
    }

    fun deleteTodo(todo: Todo) = viewModelScope.launch {
        Log.d("TodoViewModel", "Deleting todo: id=${todo.id}, title=${todo.title}")
        repository.deleteTodo(todo)
    }

    fun toggleDone(todo: Todo) = viewModelScope.launch {
        Log.d("TodoViewModel", "BEFORE toggle - id=${todo.id}, title=${todo.title}, isDone=${todo.isDone}")
        repository.updateTodo(todo)
        Log.d("TodoViewModel", "AFTER toggle - Database update called")
    }
}
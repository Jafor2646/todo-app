package com.example.todo.data

import android.util.Log
import kotlinx.coroutines.flow.Flow

class TodoRepository(private val dao: TodoDao) {
    val allTodos: Flow<List<Todo>> = dao.getAllTodos()

    suspend fun addTodo(todo: Todo) {
        Log.d("TodoRepository", "Adding todo: ${todo.title}")
        dao.insertTodo(todo)
    }

    suspend fun deleteTodo(todo: Todo) {
        Log.d("TodoRepository", "Deleting todo: id=${todo.id}")
        dao.deleteTodo(todo)
    }

    suspend fun updateTodo(todo: Todo) {
        Log.d("TodoRepository", "Updating todo: id=${todo.id}, isDone=${todo.isDone}")
        dao.insertTodo(todo)
    }
}
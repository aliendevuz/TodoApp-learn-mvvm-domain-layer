package uz.alien.todoapp.presentation.todo.model

import uz.alien.todoapp.domain.todo.model.Todo

data class TodoUiState(
    val isLoading: Boolean = false,
    val todos: List<Todo> = emptyList(),
    val errorMessage: String? = null
)

package uz.alien.todoapp.domain.todo.repository

import uz.alien.todoapp.domain.common.model.PaginatedResult
import uz.alien.todoapp.domain.todo.model.Todo
import uz.alien.todoapp.domain.todo.model.TodoId

interface TodoRepository {

    suspend fun getTodos(limit: Int, offset: Int): PaginatedResult<Todo>
    suspend fun createTodo(todo: Todo)
    suspend fun updateTodo(updatedTodo: Todo)
    suspend fun deleteTodo(id: TodoId)
}

package uz.alien.todoapp.data.repository

import uz.alien.todoapp.domain.common.model.PaginatedResult
import uz.alien.todoapp.domain.todo.model.Timestamp
import uz.alien.todoapp.domain.todo.model.Todo
import uz.alien.todoapp.domain.todo.model.TodoDescription
import uz.alien.todoapp.domain.todo.model.TodoId
import uz.alien.todoapp.domain.todo.model.TodoStatus
import uz.alien.todoapp.domain.todo.model.TodoTitle
import uz.alien.todoapp.domain.todo.repository.TodoRepository

class TodoRepositoryImpl: TodoRepository {
    override suspend fun getTodos(
        limit: Int,
        offset: Int
    ): PaginatedResult<Todo> {
        return PaginatedResult(
            items = listOf(
                Todo(
                    id = TodoId.generate(),
                    title = TodoTitle("Todo 1"),
                    description = TodoDescription("Description 1"),
                    status = TodoStatus.ACTIVE,
                    createdAt = Timestamp.now()
                ),
                Todo(
                    id = TodoId.generate(),
                    title = TodoTitle("Todo 2"),
                    description = TodoDescription("Description 2"),
                    status = TodoStatus.ACTIVE,
                    createdAt = Timestamp.now()
                ),
                Todo(
                    id = TodoId.generate(),
                    title = TodoTitle("Todo 3"),
                    description = TodoDescription("Description 3"),
                    status = TodoStatus.ACTIVE,
                    createdAt = Timestamp.now()
                ),Todo(
                    id = TodoId.generate(),
                    title = TodoTitle("Todo 4"),
                    description = TodoDescription("Description 4"),
                    status = TodoStatus.ACTIVE,
                    createdAt = Timestamp.now()
                ),

            ),
            total = 4,
            limit = limit,
            offset = offset
        )
    }

    override suspend fun createTodo(todo: Todo) {
        //
    }

    override suspend fun updateTodo(updatedTodo: Todo) {
        //
    }

    override suspend fun deleteTodo(id: TodoId) {
        //
    }
}

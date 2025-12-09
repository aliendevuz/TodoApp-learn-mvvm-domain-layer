package uz.alien.todoapp.domain.todo.usecase

import uz.alien.todoapp.domain.common.model.DomainException
import uz.alien.todoapp.domain.common.usecase.UseCase
import uz.alien.todoapp.domain.todo.model.Timestamp
import uz.alien.todoapp.domain.todo.model.Todo
import uz.alien.todoapp.domain.todo.model.TodoDescription
import uz.alien.todoapp.domain.todo.model.TodoId
import uz.alien.todoapp.domain.todo.model.TodoStatus
import uz.alien.todoapp.domain.todo.model.TodoTitle
import uz.alien.todoapp.domain.todo.repository.TodoRepository

class CreateTodoUseCase(
    val todoRepository: TodoRepository
): UseCase<CreateTodoUseCase.Input, Unit> {

    data class Input(
        val title: String,
        val description: String
    )

    override suspend fun invoke(input: Input) {

        val todo = Todo(
            id = TodoId.generate(),
            status = TodoStatus.ACTIVE,
            title = TodoTitle(input.title),
            description = TodoDescription(input.description),
            createdAt = Timestamp.now()
        )

        try {
            todoRepository.createTodo(todo)
        } catch (throwable: Throwable) {
            if (throwable is DomainException) {
                throw throwable
            }

            throw DomainException.OperationFailed(
                operation = "createTodo",
                reason = throwable.message ?: "Unknown error",
                cause = throwable
            )
        }
    }
}

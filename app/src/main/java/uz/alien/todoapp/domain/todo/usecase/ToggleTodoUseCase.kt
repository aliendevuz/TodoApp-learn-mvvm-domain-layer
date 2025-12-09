package uz.alien.todoapp.domain.todo.usecase

import uz.alien.todoapp.domain.common.model.DomainException
import uz.alien.todoapp.domain.common.usecase.UseCase
import uz.alien.todoapp.domain.todo.model.Todo
import uz.alien.todoapp.domain.todo.repository.TodoRepository

class ToggleTodoUseCase(
    private val todoRepository: TodoRepository
) : UseCase<ToggleTodoUseCase.Input, Unit> {

    data class Input(
        val todo: Todo
    )

    override suspend fun invoke(input: Input) {
        val updatedTodo = input.todo.toggleStatus()
        try {
            todoRepository.updateTodo(updatedTodo)
        } catch (throwable: Throwable) {
            if (throwable is DomainException) {
                throw throwable
            }

            throw DomainException.OperationFailed(
                operation = "toggleTodo",
                reason = throwable.message ?: "Unknown error",
                cause = throwable
            )
        }
    }
}

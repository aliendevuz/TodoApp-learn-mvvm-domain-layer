package uz.alien.todoapp.domain.todo.usecase

import uz.alien.todoapp.domain.common.model.DomainException
import uz.alien.todoapp.domain.common.usecase.UseCase
import uz.alien.todoapp.domain.todo.model.TodoId
import uz.alien.todoapp.domain.todo.repository.TodoRepository

class DeleteTodoUseCase(
    val todoRepository: TodoRepository
): UseCase<DeleteTodoUseCase.Input, Unit> {

    data class Input(
        val id: TodoId
    )

    override suspend operator fun invoke(input: Input) {

        try {
            todoRepository.deleteTodo(input.id)
        } catch (throwable: Throwable) {
            if (throwable is DomainException) {
                throw throwable
            }

            throw DomainException.OperationFailed(
                operation = "deleteTodo",
                reason = throwable.message ?: "Unknown error",
                cause = throwable
            )
        }
    }
}

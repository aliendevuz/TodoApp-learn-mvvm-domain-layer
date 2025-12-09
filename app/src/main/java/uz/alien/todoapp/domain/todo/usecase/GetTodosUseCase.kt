package uz.alien.todoapp.domain.todo.usecase

import uz.alien.todoapp.domain.common.model.DomainException
import uz.alien.todoapp.domain.common.model.PaginatedResult
import uz.alien.todoapp.domain.common.usecase.UseCase
import uz.alien.todoapp.domain.todo.model.Todo
import uz.alien.todoapp.domain.todo.repository.TodoRepository

class GetTodosUseCase(
    private val todoRepository: TodoRepository
) : UseCase<GetTodosUseCase.Input, PaginatedResult<Todo>> {

    data class Input(
        val limit: Int,
        val offset: Int,
    )

    override suspend fun invoke(input: Input): PaginatedResult<Todo> {

        if (input.limit <= 0) {
            throw DomainException.ValidationError(
                field = "limit",
                reason = "must be greater than 0"
            )
        }

        if (input.offset < 0) {
            throw DomainException.ValidationError(
                field = "offset",
                reason = "must be greater than or equal to 0"
            )
        }

        try {
            return todoRepository.getTodos(input.limit, input.offset)
        } catch (throwable: Throwable) {
            if (throwable is DomainException) {
                throw throwable
            }

            throw DomainException.OperationFailed(
                operation = "getTodos",
                reason = throwable.message ?: "Unknown error",
                cause = throwable
            )
        }
    }
}

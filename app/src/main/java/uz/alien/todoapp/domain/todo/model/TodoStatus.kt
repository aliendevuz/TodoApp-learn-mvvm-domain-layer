package uz.alien.todoapp.domain.todo.model

enum class TodoStatus {
    ACTIVE,
    COMPLETED;

    fun isActive() = this == ACTIVE
    fun isCompleted() = this == COMPLETED
}

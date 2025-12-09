package uz.alien.todoapp.domain.todo.model

data class Todo(
    val id: TodoId,
    val status: TodoStatus,
    val title: TodoTitle,
    val description: TodoDescription,
    val createdAt: Timestamp,
    val updatedAt: Timestamp? = null,
) {
    init {
        updatedAt?.let { require(createdAt.value <= it.value) { "Todo created at must not be after updated at" } }
    }

    fun markAsCompleted(): Todo = copy(status = TodoStatus.COMPLETED, updatedAt = Timestamp.now())

    fun markAsActive(): Todo = copy(status = TodoStatus.ACTIVE, updatedAt = Timestamp.now())

    fun toggleStatus(): Todo = if (status == TodoStatus.ACTIVE) markAsCompleted() else markAsActive()

    fun editTodo(title: TodoTitle, description: TodoDescription): Todo = copy(title = title, description = description, updatedAt = Timestamp.now())
}

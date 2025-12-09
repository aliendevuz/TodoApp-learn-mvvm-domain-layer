package uz.alien.todoapp.domain.todo.model

@JvmInline
value class TodoDescription(val value: String) {
    init {
        require(value.isNotBlank()) { "Todo description must not be blank" }
    }
}

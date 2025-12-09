package uz.alien.todoapp.domain.todo.model

@JvmInline
value class TodoTitle(val value: String) {
    init {
        require(value.isNotBlank()) { "Todo title must not be blank" }
    }
}

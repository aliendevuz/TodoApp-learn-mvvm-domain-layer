package uz.alien.todoapp.domain.todo.model

import java.util.UUID

@JvmInline
value class TodoId (val value: String) {

    init {
        require(value.isNotBlank()) { "TodoId must not be blank" }
    }

    companion object {
        fun generate(): TodoId = TodoId(UUID.randomUUID().toString())
    }
}

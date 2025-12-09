package uz.alien.todoapp.domain.todo.model

@JvmInline
value class Timestamp(val value: Long) {
    init {
        require(value >= 0) { "Timestamp must not be negative" }
    }

    companion object {
        fun now(): Timestamp = Timestamp(System.currentTimeMillis())
    }
}

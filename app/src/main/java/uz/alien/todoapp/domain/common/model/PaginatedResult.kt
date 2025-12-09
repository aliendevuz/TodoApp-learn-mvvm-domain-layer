package uz.alien.todoapp.domain.common.model

data class PaginatedResult<T>(
    val items: List<T>,
    val total: Int,
    val limit: Int,
    val offset: Int,
)

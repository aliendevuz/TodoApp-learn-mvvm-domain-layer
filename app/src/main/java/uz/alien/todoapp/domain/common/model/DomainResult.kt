package uz.alien.todoapp.domain.common.model

sealed class DomainResult<out T> {
    data class Success<out T>(val data: T) : DomainResult<T>()
    data class Error(val exception: DomainException) : DomainResult<Nothing>()
    object Loading : DomainResult<Nothing>()
}

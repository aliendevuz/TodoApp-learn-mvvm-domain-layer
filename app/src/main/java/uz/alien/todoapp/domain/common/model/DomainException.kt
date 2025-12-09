package uz.alien.todoapp.domain.common.model

sealed class DomainException(message: String) : Exception(message) {

    data class NotFound(
        val entityId: String
    ) : DomainException("Entity with id $entityId not found")

    data class ValidationError(
        val field: String,
        val reason: String
    ) : DomainException("Validation failed for $field: $reason")

    data class OperationFailed(
        val operation: String,
        val reason: String,
        override val cause: Throwable? = null
    ) : DomainException("$operation failed: $reason")

    class Unauthorized : DomainException("User is not authorized")

    class NetworkError : DomainException("Network connection failed")
}

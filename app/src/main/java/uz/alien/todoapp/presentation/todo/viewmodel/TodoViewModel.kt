package uz.alien.todoapp.presentation.todo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import uz.alien.todoapp.domain.common.model.DomainException
import uz.alien.todoapp.domain.todo.usecase.CreateTodoUseCase
import uz.alien.todoapp.domain.todo.usecase.DeleteTodoUseCase
import uz.alien.todoapp.domain.todo.usecase.GetTodosUseCase
import uz.alien.todoapp.domain.todo.usecase.ToggleTodoUseCase
import uz.alien.todoapp.presentation.todo.model.TodoUiState

@HiltViewModel
class TodoViewModel @Inject constructor(
    private val getTodosUseCase: GetTodosUseCase,
    private val createTodoUseCase: CreateTodoUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase,
    private val deleteTodoUseCase: DeleteTodoUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(TodoUiState())
    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()

    init {
        loadTodos()
    }

    fun loadTodos(limit: Int = 10, offset: Int = 0) {
        viewModelScope.launch {

            // 1) Loading boshlanadi (eski data o'chmaydi)
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            try {
                // 2) UseCase chaqiriladi
                val result = getTodosUseCase(
                    GetTodosUseCase.Input(limit, offset)
                )

                // 3) muvaffaqiyatli bo‘lsa
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        todos = result.items,
                        errorMessage = null
                    )
                }

            } catch (e: DomainException) {

                // 4) DomainError bo‘lsa UI message
                val message = when (e) {
                    is DomainException.ValidationError ->
                        "Validation error: ${e.field} ${e.reason}"

                    is DomainException.NotFound ->
                        "No todos found"

                    is DomainException.Unauthorized ->
                        "Not authorized"

                    is DomainException.OperationFailed ->
                        "Failed to load todos: ${e.reason}"

                    else -> e.message ?: "Unexpected error"
                }

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = message
                    )
                }
            }
        }
    }
}

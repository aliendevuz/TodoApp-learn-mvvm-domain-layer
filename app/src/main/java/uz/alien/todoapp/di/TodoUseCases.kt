package uz.alien.todoapp.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import uz.alien.todoapp.domain.todo.repository.TodoRepository
import uz.alien.todoapp.domain.todo.usecase.CreateTodoUseCase
import uz.alien.todoapp.domain.todo.usecase.DeleteTodoUseCase
import uz.alien.todoapp.domain.todo.usecase.GetTodosUseCase
import uz.alien.todoapp.domain.todo.usecase.ToggleTodoUseCase

@Module
@InstallIn(SingletonComponent::class)
object TodoUseCases {

    @Provides
    fun provideGetTodosUseCase(todoRepository: TodoRepository): GetTodosUseCase {
        return GetTodosUseCase(todoRepository)
    }

    @Provides
    fun provideCreateTodoUseCase(todoRepository: TodoRepository): CreateTodoUseCase {
        return CreateTodoUseCase(todoRepository)
    }

    @Provides
    fun provideToggleTodoUseCase(todoRepository: TodoRepository): ToggleTodoUseCase {
        return ToggleTodoUseCase(todoRepository)
    }

    @Provides
    fun provideDeleteTodoUseCase(todoRepository: TodoRepository): DeleteTodoUseCase {
        return DeleteTodoUseCase(todoRepository)
    }
}

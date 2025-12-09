package uz.alien.todoapp.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import uz.alien.todoapp.data.repository.TodoRepositoryImpl
import uz.alien.todoapp.domain.todo.repository.TodoRepository

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun provideTodoRepository(): TodoRepository = TodoRepositoryImpl()
}

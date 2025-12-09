package uz.alien.todoapp.domain.common.usecase

import kotlinx.coroutines.flow.Flow

interface UseCase<in Input, out Output> {
    suspend operator fun invoke(input: Input): Output
}

interface NoInputUseCase<out Output> {
    suspend operator fun invoke(): Output
}

interface FlowUseCase<in Input, out Output> {
    operator fun invoke(input: Input): Flow<Output>
}

interface NoInputFlowUseCase<out Output> {
    operator fun invoke(): Flow<Output>
}

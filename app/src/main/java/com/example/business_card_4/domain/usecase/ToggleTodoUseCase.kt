package com.example.business_card_4.domain.usecase

import com.example.business_card_4.domain.repository.TodoRepository
import javax.inject.Inject


class ToggleTodoUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(id: Int) = repository.toggleTodo(id) //позволяет вызывать экземпляр класса как функцию
}
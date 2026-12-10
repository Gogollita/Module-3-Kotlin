package com.example.business_card_4.domain.usecase

import com.example.business_card_4.domain.model.TodoItem
import com.example.business_card_4.domain.repository.TodoRepository
import javax.inject.Inject

class GetTodosUseCase @Inject constructor(
    private val repository: TodoRepository //внедряем не impl потому что можно будет легко заменить и хардкодить это не надо
) {
    suspend operator fun invoke(): List<TodoItem> { //позволяет вызывать экземпляр класса как обычную функцию
        val todos = repository.getTodos()
        return todos
    }
}



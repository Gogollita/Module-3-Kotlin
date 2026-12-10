package com.example.business_card_4.domain.usecase

import com.example.business_card_4.domain.model.TodoItem
import com.example.business_card_4.domain.repository.TodoRepository
import javax.inject.Inject

class GetTodoUseCase @Inject constructor(
    private val repository: TodoRepository
){
    suspend operator fun invoke(id: Int): TodoItem { //позволяет вызывать экземпляр класса как обычную функцию
        val todo = repository.getTodoById(id)
        return todo
    }
}
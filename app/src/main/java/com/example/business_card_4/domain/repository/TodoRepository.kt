package com.example.business_card_4.domain.repository

import com.example.business_card_4.domain.model.TodoItem

//нужен для описания того, что нужно. имеет нужные функции
interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun getTodoById(id: Int): TodoItem
    suspend fun toggleTodo(id: Int)
}

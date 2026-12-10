package com.example.business_card_4.data.repository

import com.example.business_card_4.data.local.TodoJsonDataSource
import com.example.business_card_4.data.model.toTodoItem
import com.example.business_card_4.domain.model.TodoItem
import com.example.business_card_4.domain.repository.TodoRepository
import javax.inject.Inject

//передаватель данных
//берет данные из local, переводит их под формат todoItemDto и отдает
class TodoRepositoryImpl @Inject constructor(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {
    override suspend fun getTodos(): List<TodoItem> {
        return dataSource.getTodos().map { it.toTodoItem() }
    }

    override suspend fun getTodoById(id: Int): TodoItem {
        return dataSource.getTodoById(id)
    }

    override suspend fun toggleTodo(id: Int) {
        return dataSource.toggleTodo(id)
    }
}
package com.example.business_card_4.domain.model

data class TodoListState(
    val todos: List<TodoItem> = emptyList(),
    val doneCount: Int = 0
)
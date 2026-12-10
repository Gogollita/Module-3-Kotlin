package com.example.business_card_4.data.model

import com.example.business_card_4.domain.model.TodoItem

//то, как эти данные выглядят
data class TodoItemDto(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean
)

fun TodoItemDto.toTodoItem(): TodoItem {
    return TodoItem(
        id = id,
        title = title,
        description = description,
        isCompleted = isCompleted
    )
}

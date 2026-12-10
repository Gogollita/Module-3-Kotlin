package com.example.business_card_4.data.local

import android.content.Context
import com.example.business_card_4.data.model.TodoItemDto
import com.example.business_card_4.data.model.toTodoItem
import com.example.business_card_4.domain.model.TodoItem
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

//чтение данных из файла. Достаем здесь данные с устройства
@Singleton
class TodoJsonDataSource @Inject constructor(
    @ApplicationContext private val context: Context //контекст всего приложения берем, а не толька отдельного одного экрана
) {
    private val gson = Gson()
    private var cachedTasks: MutableList<TodoItemDto>? = null
    fun getTodos(): List<TodoItemDto> {
        if (cachedTasks == null) {
            val json = context.assets.open("todos.json").bufferedReader().use { it.readText() }
            val type = object : TypeToken<List<TodoItemDto>>() {}.type
            cachedTasks = gson.fromJson<List<TodoItemDto>>(json, type).toMutableList()
        }
        return cachedTasks!!.toList() // возвращаем копию списка, чтобы StateFlow заметил изменения
    }

    fun getTodoById(taskId: Int): TodoItem {
        val tasks = getTodos()
        val idx = tasks.indexOfFirst{ it.id == taskId }
        return tasks[idx].toTodoItem()
    }

    fun toggleTodo(taskId: Int){
        val tasks = getTodos().toMutableList()
        val idx = tasks.indexOfFirst { it.id == taskId }
        if(idx != -1){
            tasks[idx] = tasks[idx].copy(isCompleted = !tasks[idx].isCompleted)
            cachedTasks = tasks
        }
    }
}
package com.example.business_card_4

import com.example.business_card_4.domain.model.TodoItem
import com.example.business_card_4.domain.repository.TodoRepository
import com.example.business_card_4.domain.usecase.GetTodosUseCase
import com.example.business_card_4.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */

class FakeTodoRepository : TodoRepository {

    private val todos = mutableListOf(
        TodoItem(id = 1, title = "Купить молоко", description = "2 литра, обезжиренное", isCompleted = false),
        TodoItem(id = 2, title = "Позвонить маме", description = "Спросить про выходные", isCompleted = true),
        TodoItem(id = 3, title = "Сделать ДЗ по Android", description = "Clean Architecture + Compose", isCompleted = false)
    )

    override suspend fun getTodos(): List<TodoItem> = todos.toList()

    override suspend fun getTodoById(id: Int): TodoItem = todos.first { it.id == id }

    override suspend fun toggleTodo(id: Int) {
        val index = todos.indexOfFirst { it.id == id }
        if (index != -1) {
            todos[index] = todos[index].copy(isCompleted = !todos[index].isCompleted)
        }
    }
}
class ExampleUnitTest {
    @Test
    fun getTodosThreeTodos() {
        runBlocking {
            val getTodos = GetTodosUseCase(FakeTodoRepository())

            val result = getTodos()

            assertEquals(3, result.size)
            assertEquals(listOf(1, 2, 3), result.map { it.id })
        }
    }

    @Test
    fun toggleTodoIsCompleted() {
        runBlocking {
            val repository = FakeTodoRepository()
            val toggleTodo = ToggleTodoUseCase(repository)

            // задача 1 сначала не выполнена
            assertFalse(repository.getTodoById(1).isCompleted)

            toggleTodo(1)
            assertTrue(repository.getTodoById(1).isCompleted)

            // повторное нажатие возвращает обратно
            toggleTodo(1)
            assertFalse(repository.getTodoById(1).isCompleted)
        }
    }
}

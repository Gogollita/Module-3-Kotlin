package com.example.business_card_4.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.business_card_4.domain.model.TodoListState
import com.example.business_card_4.domain.usecase.GetTodosUseCase
import com.example.business_card_4.domain.usecase.ToggleTodoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoViewModel @Inject constructor(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase
) : ViewModel() {
    //для безопасности, _todos приватный и будет меняться только внутри класса
    private val _todos = MutableStateFlow(TodoListState()) //можно менять только во ViewModel
    val todos: StateFlow<TodoListState> = _todos.asStateFlow() //asStateFlow делает только для чтения

    init {
        getTodos()
    }

    private fun getTodos() {
        viewModelScope.launch {
            val list = getTodosUseCase()
            _todos.value = TodoListState(
                todos = list,
                doneCount = list.count { it.isCompleted }
            )
        }
    }

    fun toggleTodo(id: Int) {
        viewModelScope.launch {
            toggleTodoUseCase(id)
            getTodos()
        }
    }

}
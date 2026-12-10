package com.example.business_card_4.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.business_card_4.domain.model.TodoDetailState
import com.example.business_card_4.domain.model.TodoListState
import com.example.business_card_4.domain.usecase.GetTodoUseCase
import com.example.business_card_4.navigation.DetailRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.toRoute

@HiltViewModel
class TodoDetailViewModel @Inject constructor(
    private val getTodoUseCase: GetTodoUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val _todo = MutableStateFlow(TodoDetailState()) //можно менять только во ViewModel
    val todo: StateFlow<TodoDetailState> = _todo.asStateFlow() //asStateFlow делает только для чтения

    init {
        val route = savedStateHandle.toRoute<DetailRoute>() //позволяет класть аргументы при навигации
        getTodo(route.taskId)
    }

    fun getTodo(taskId: Int){
        viewModelScope.launch {
            val list = getTodoUseCase(taskId)
            _todo.value = TodoDetailState(
                title = list.title,
                description = list.description,
                isCompleted = list.isCompleted
            )
        }
    }

}
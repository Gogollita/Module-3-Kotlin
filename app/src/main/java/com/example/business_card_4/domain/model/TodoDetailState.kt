package com.example.business_card_4.domain.model

import android.content.ClipDescription

data class TodoDetailState(
    val title: String = "",
    val description: String = "",
    val isCompleted: Boolean = false
)
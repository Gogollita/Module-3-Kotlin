package com.example.business_card_4

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ProfileViewModel : ViewModel() {
    var cnt by mutableIntStateOf(1)
        private set

    fun addCount() {
        cnt++
    }
}
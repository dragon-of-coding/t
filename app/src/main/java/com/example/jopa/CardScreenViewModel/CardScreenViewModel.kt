package com.example.jopa.CardScreenViewModel

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.example.jopa.CardScreenView.CardState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update


class CardScreenViewModel : ViewModel() {

    private val _cardState = MutableStateFlow(CardState.INACTIVE)
    val cardState: StateFlow<CardState> = _cardState.asStateFlow()

    private val _count = MutableStateFlow(1)
    val count = _count.asStateFlow()


    fun onClick() {
        _cardState.update { state ->
            if (state == CardState.INACTIVE) CardState.ACTIVE else CardState.INACTIVE
        }
    }

    fun onPlus() {
        _count.value = _count.value + 1
    }

    fun onMinus() {
        _count.value = (_count.value - 1).coerceAtLeast(1)
    }
}


package com.example.jopa.CardScreenViewModel

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update


data class BottomSheet(
    val isVisible: Boolean = false,
    val title: String = "",
    val subtitle: String = "Описание",
    val description: String = "",
    val consumptionLabel: String = "Примерный расход:",
    val consumptionValue: String = "",
    val buttonText: String = ""

)

class BottomSheetViewModel : ViewModel() {
    private val _bottomState = MutableStateFlow(BottomSheet())
    val bottomState: StateFlow<BottomSheet> = _bottomState

    fun open() {
        _bottomState.value = BottomSheet(
            isVisible = true,
            title = "Рубашка воскресенье для машинного вязания",
            subtitle = "Описание",
            description = "Мой выбор для этих шапок – кардные составы, которые раскрываются деликатным пушком. Кашемиры, мериносы, смесовки с ними отлично подойдут на шапку.\n" +
                    "Кардные составы берите в большое количество сложений, вязать будем резинку 1х1, плотненько.\n" +
                    "Пряжу 1400-1500м в 100г в 4 сложения, пряжу 700м в 2 сложения. Ориентир для конечной толщины – 300-350м в 100г.\n" +
                    "Артикулы, из которых мы вязали эту модель: Zermatt Zegna Baruffa, Cashfive, Baby Cashmere Loro Piana, Soft Donegal и другие.\n" +
                    "Примерный расход на шапку с подгибом 70-90г.",
            consumptionValue = "80-90 г",
            buttonText = "Добавить за 690 ₽"
        )
    }

    fun close(){
        _bottomState.update { it.copy(isVisible = false) }
    }


}
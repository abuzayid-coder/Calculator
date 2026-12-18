package com.example.calculator.model

data class CalculationHistoryItem(
    val id: String = java.util.UUID.randomUUID().toString(),
    val expression: String,
    val result: String,
    val timestamp: Long = System.currentTimeMillis()
)

data class CalculatorState(
    val expression: String = "",
    val result: String = "0",
    val history: List<CalculationHistoryItem> = emptyList(),
    val theme: CalculatorThemeOption = CalculatorThemeOption.DARK_NEON,
    val showHistorySheet: Boolean = false,
    val showThemeDialog: Boolean = false
)

sealed interface CalculatorAction {
    data class Number(val number: String) : CalculatorAction
    data class Operation(val symbol: String) : CalculatorAction
    object Clear : CalculatorAction
    object Delete : CalculatorAction
    object Decimal : CalculatorAction
    object ToggleSign : CalculatorAction
    object Percentage : CalculatorAction
    object Calculate : CalculatorAction
    data class SelectTheme(val theme: CalculatorThemeOption) : CalculatorAction
    object ToggleHistorySheet : CalculatorAction
    object ClearHistory : CalculatorAction
    object ToggleThemeDialog : CalculatorAction
}

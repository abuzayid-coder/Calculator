package com.example.calculator.ui

import androidx.lifecycle.ViewModel
import com.example.calculator.logic.CalculatorEngine
import com.example.calculator.model.CalculationHistoryItem
import com.example.calculator.model.CalculatorAction
import com.example.calculator.model.CalculatorState
import com.example.calculator.model.CalculatorThemeOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CalculatorViewModel : ViewModel() {

    private val _state = MutableStateFlow(CalculatorState())
    val state: StateFlow<CalculatorState> = _state.asStateFlow()

    private var isNewCalculation = false

    fun onAction(action: CalculatorAction) {
        when (action) {
            is CalculatorAction.Number -> enterNumber(action.number)
            is CalculatorAction.Operation -> enterOperation(action.symbol)
            is CalculatorAction.Clear -> clear()
            is CalculatorAction.Delete -> delete()
            is CalculatorAction.Decimal -> enterDecimal()
            is CalculatorAction.ToggleSign -> toggleSign()
            is CalculatorAction.Percentage -> enterPercentage()
            is CalculatorAction.Calculate -> calculate()
            is CalculatorAction.SelectTheme -> selectTheme(action.theme)
            is CalculatorAction.ToggleThemeDialog -> toggleThemeDialog()
            is CalculatorAction.ToggleHistorySheet -> toggleHistorySheet()
            is CalculatorAction.ClearHistory -> clearHistory()
        }
    }

    private fun enterNumber(number: String) {
        _state.update { currentState ->
            val newExpr = if (isNewCalculation) {
                isNewCalculation = false
                number
            } else {
                currentState.expression + number
            }
            val newResult = CalculatorEngine.evaluate(newExpr)
            currentState.copy(
                expression = newExpr,
                result = newResult
            )
        }
    }

    private fun enterOperation(symbol: String) {
        isNewCalculation = false
        _state.update { currentState ->
            val expr = currentState.expression
            val newExpr = when {
                expr.isEmpty() -> {
                    if (currentState.result != "0" && currentState.result != "Error" && currentState.result != "Cannot divide by 0") {
                        "${currentState.result} $symbol "
                    } else {
                        "0 $symbol "
                    }
                }
                expr.endsWith(" + ") || expr.endsWith(" - ") || expr.endsWith(" × ") || expr.endsWith(" ÷ ") -> {
                    expr.dropLast(3) + " $symbol "
                }
                else -> {
                    "$expr $symbol "
                }
            }
            currentState.copy(expression = newExpr)
        }
    }

    private fun clear() {
        isNewCalculation = false
        _state.update { currentState ->
            currentState.copy(
                expression = "",
                result = "0"
            )
        }
    }

    private fun delete() {
        if (isNewCalculation) {
            clear()
            return
        }
        _state.update { currentState ->
            val expr = currentState.expression
            if (expr.isEmpty()) return@update currentState

            val newExpr = when {
                expr.endsWith(" + ") || expr.endsWith(" - ") || expr.endsWith(" × ") || expr.endsWith(" ÷ ") -> {
                    expr.dropLast(3)
                }
                else -> {
                    expr.dropLast(1)
                }
            }
            val newResult = if (newExpr.isEmpty()) "0" else CalculatorEngine.evaluate(newExpr)
            currentState.copy(
                expression = newExpr,
                result = newResult
            )
        }
    }

    private fun enterDecimal() {
        _state.update { currentState ->
            val expr = currentState.expression
            val parts = expr.split(" ")
            val lastPart = parts.lastOrNull() ?: ""

            val newExpr = when {
                isNewCalculation -> {
                    isNewCalculation = false
                    "0."
                }
                lastPart.isEmpty() || expr.endsWith(" ") -> {
                    "${expr}0."
                }
                !lastPart.contains(".") -> {
                    "$expr."
                }
                else -> expr
            }

            val newResult = CalculatorEngine.evaluate(newExpr)
            currentState.copy(
                expression = newExpr,
                result = newResult
            )
        }
    }

    private fun toggleSign() {
        _state.update { currentState ->
            val expr = currentState.expression
            if (expr.isEmpty()) {
                val currentRes = currentState.result
                if (currentRes != "0" && currentRes != "Error") {
                    val toggled = if (currentRes.startsWith("-")) currentRes.drop(1) else "-$currentRes"
                    return@update currentState.copy(result = toggled)
                }
                return@update currentState
            }

            val parts = expr.split(" ").toMutableList()
            val lastPart = parts.lastOrNull() ?: return@update currentState

            if (lastPart.isEmpty() || lastPart == "+" || lastPart == "-" || lastPart == "×" || lastPart == "÷") {
                return@update currentState
            }

            val toggledPart = if (lastPart.startsWith("-")) {
                lastPart.drop(1)
            } else {
                "-$lastPart"
            }

            parts[parts.size - 1] = toggledPart
            val newExpr = parts.joinToString(" ")
            val newResult = CalculatorEngine.evaluate(newExpr)
            currentState.copy(
                expression = newExpr,
                result = newResult
            )
        }
    }

    private fun enterPercentage() {
        _state.update { currentState ->
            val expr = currentState.expression
            if (expr.isEmpty() || expr.endsWith(" ")) return@update currentState

            val newExpr = "$expr%"
            val newResult = CalculatorEngine.evaluate(newExpr)
            currentState.copy(
                expression = newExpr,
                result = newResult
            )
        }
    }

    private fun calculate() {
        _state.update { currentState ->
            val expr = currentState.expression
            if (expr.isEmpty()) return@update currentState

            val finalResult = CalculatorEngine.evaluate(expr)
            if (finalResult == "Error" || finalResult == "Cannot divide by 0") {
                return@update currentState.copy(result = finalResult)
            }

            val historyItem = CalculationHistoryItem(
                expression = expr,
                result = finalResult
            )
            val updatedHistory = listOf(historyItem) + currentState.history

            isNewCalculation = true
            currentState.copy(
                expression = expr,
                result = finalResult,
                history = updatedHistory
            )
        }
    }

    private fun selectTheme(theme: CalculatorThemeOption) {
        _state.update { it.copy(theme = theme, showThemeDialog = false) }
    }

    private fun toggleThemeDialog() {
        _state.update { it.copy(showThemeDialog = !it.showThemeDialog) }
    }

    private fun toggleHistorySheet() {
        _state.update { it.copy(showHistorySheet = !it.showHistorySheet) }
    }

    private fun clearHistory() {
        _state.update { it.copy(history = emptyList()) }
    }
}

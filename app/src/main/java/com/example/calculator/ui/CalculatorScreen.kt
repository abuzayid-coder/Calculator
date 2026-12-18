package com.example.calculator.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.calculator.model.CalculatorAction
import com.example.calculator.model.CalculatorState
import com.example.calculator.ui.components.CalculatorButton
import com.example.calculator.ui.components.CalculatorDisplay
import com.example.calculator.ui.components.HistoryBottomSheet
import com.example.calculator.ui.components.ThemeSelectorModal

@Composable
fun CalculatorScreen(
    state: CalculatorState,
    onAction: (CalculatorAction) -> Unit,
    modifier: Modifier = Modifier
) {
    val theme = state.theme

    val animatedBgColor by animateColorAsState(
        targetValue = theme.backgroundColor,
        animationSpec = tween(durationMillis = 400),
        label = "bg_color_anim"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(animatedBgColor)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Display Area (Upper Portion)
            CalculatorDisplay(
                expression = state.expression,
                result = state.result,
                theme = theme,
                onHistoryClick = { onAction(CalculatorAction.ToggleHistorySheet) },
                onThemeClick = { onAction(CalculatorAction.ToggleThemeDialog) },
                modifier = Modifier.weight(1.2f)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Keypad Grid Area (Lower Portion)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1.8f)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                // Row 1: AC, ⌫, %, ÷
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    CalculatorButton(
                        symbol = "AC",
                        backgroundColor = theme.actionBtnColor,
                        textColor = theme.actionTextColor,
                        fontSize = 22,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Clear) }
                    )
                    CalculatorButton(
                        symbol = "⌫",
                        backgroundColor = theme.actionBtnColor,
                        textColor = theme.actionTextColor,
                        fontSize = 22,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Delete) }
                    )
                    CalculatorButton(
                        symbol = "%",
                        backgroundColor = theme.actionBtnColor,
                        textColor = theme.actionTextColor,
                        fontSize = 22,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Percentage) }
                    )
                    CalculatorButton(
                        symbol = "÷",
                        backgroundColor = theme.operatorBtnColor,
                        textColor = theme.operatorTextColor,
                        fontSize = 28,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Operation("÷")) }
                    )
                }

                // Row 2: 7, 8, 9, ×
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    CalculatorButton(
                        symbol = "7",
                        backgroundColor = theme.numberBtnColor,
                        textColor = theme.numberTextColor,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Number("7")) }
                    )
                    CalculatorButton(
                        symbol = "8",
                        backgroundColor = theme.numberBtnColor,
                        textColor = theme.numberTextColor,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Number("8")) }
                    )
                    CalculatorButton(
                        symbol = "9",
                        backgroundColor = theme.numberBtnColor,
                        textColor = theme.numberTextColor,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Number("9")) }
                    )
                    CalculatorButton(
                        symbol = "×",
                        backgroundColor = theme.operatorBtnColor,
                        textColor = theme.operatorTextColor,
                        fontSize = 28,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Operation("×")) }
                    )
                }

                // Row 3: 4, 5, 6, -
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    CalculatorButton(
                        symbol = "4",
                        backgroundColor = theme.numberBtnColor,
                        textColor = theme.numberTextColor,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Number("4")) }
                    )
                    CalculatorButton(
                        symbol = "5",
                        backgroundColor = theme.numberBtnColor,
                        textColor = theme.numberTextColor,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Number("5")) }
                    )
                    CalculatorButton(
                        symbol = "6",
                        backgroundColor = theme.numberBtnColor,
                        textColor = theme.numberTextColor,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Number("6")) }
                    )
                    CalculatorButton(
                        symbol = "-",
                        backgroundColor = theme.operatorBtnColor,
                        textColor = theme.operatorTextColor,
                        fontSize = 28,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Operation("-")) }
                    )
                }

                // Row 4: 1, 2, 3, +
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    CalculatorButton(
                        symbol = "1",
                        backgroundColor = theme.numberBtnColor,
                        textColor = theme.numberTextColor,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Number("1")) }
                    )
                    CalculatorButton(
                        symbol = "2",
                        backgroundColor = theme.numberBtnColor,
                        textColor = theme.numberTextColor,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Number("2")) }
                    )
                    CalculatorButton(
                        symbol = "3",
                        backgroundColor = theme.numberBtnColor,
                        textColor = theme.numberTextColor,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Number("3")) }
                    )
                    CalculatorButton(
                        symbol = "+",
                        backgroundColor = theme.operatorBtnColor,
                        textColor = theme.operatorTextColor,
                        fontSize = 28,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Operation("+")) }
                    )
                }

                // Row 5: ±, 0, ., =
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    CalculatorButton(
                        symbol = "±",
                        backgroundColor = theme.numberBtnColor,
                        textColor = theme.numberTextColor,
                        fontSize = 22,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.ToggleSign) }
                    )
                    CalculatorButton(
                        symbol = "0",
                        backgroundColor = theme.numberBtnColor,
                        textColor = theme.numberTextColor,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Number("0")) }
                    )
                    CalculatorButton(
                        symbol = ".",
                        backgroundColor = theme.numberBtnColor,
                        textColor = theme.numberTextColor,
                        fontSize = 28,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Decimal) }
                    )
                    CalculatorButton(
                        symbol = "=",
                        backgroundColor = theme.equalsBtnColor,
                        textColor = theme.equalsTextColor,
                        fontSize = 28,
                        modifier = Modifier.weight(1f),
                        onClick = { onAction(CalculatorAction.Calculate) }
                    )
                }
            }
        }

        // Modals & Sheets
        if (state.showThemeDialog) {
            ThemeSelectorModal(
                currentTheme = theme,
                onThemeSelected = { selectedTheme ->
                    onAction(CalculatorAction.SelectTheme(selectedTheme))
                },
                onDismiss = { onAction(CalculatorAction.ToggleThemeDialog) }
            )
        }

        if (state.showHistorySheet) {
            HistoryBottomSheet(
                history = state.history,
                theme = theme,
                onItemClick = { historyItem ->
                    onAction(CalculatorAction.Number(historyItem.result))
                    onAction(CalculatorAction.ToggleHistorySheet)
                },
                onClearHistory = { onAction(CalculatorAction.ClearHistory) },
                onDismiss = { onAction(CalculatorAction.ToggleHistorySheet) }
            )
        }
    }
}

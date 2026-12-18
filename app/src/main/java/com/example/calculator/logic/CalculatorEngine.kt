package com.example.calculator.logic

import java.math.BigDecimal
import java.math.RoundingMode
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

object CalculatorEngine {

    fun evaluate(expression: String): String {
        if (expression.isBlank()) return "0"

        val sanitized = sanitizeExpression(expression)
        if (sanitized.isBlank()) return "0"

        return try {
            val tokens = tokenize(sanitized)
            if (tokens.isEmpty()) return "0"
            val result = parseAndCompute(tokens)
            formatNumber(result)
        } catch (_: ArithmeticException) {
            "Error"
        } catch (e: Exception) {
            "Error"
        }
    }

    private fun sanitizeExpression(expr: String): String {
        var clean = expr.trim()
        // If expression ends with an operator or decimal, trim it for evaluation
        while (clean.endsWith(" +") || clean.endsWith(" -") || clean.endsWith(" ×") || clean.endsWith(" ÷") || clean.endsWith(".")) {
            if (clean.endsWith(".")) {
                clean = clean.dropLast(1)
            } else {
                clean = clean.dropLast(2).trim()
            }
        }
        return clean
    }

    private fun tokenize(expr: String): List<String> {
        val tokens = mutableListOf<String>()
        val parts = expr.split(" ")
        for (part in parts) {
            if (part.isNotBlank()) {
                tokens.add(part)
            }
        }
        return tokens
    }

    private fun parseAndCompute(tokens: List<String>): BigDecimal {
        if (tokens.isEmpty()) return BigDecimal.ZERO

        // Step 1: Process Percentages (%) and unary operations
        val step1Tokens = mutableListOf<String>()
        var i = 0
        while (i < tokens.size) {
            val token = tokens[i]
            if (token.endsWith("%")) {
                val numStr = token.dropLast(1)
                val num = numStr.toBigDecimalOrNull() ?: BigDecimal.ZERO
                step1Tokens.add(num.divide(BigDecimal("100"), 10, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString())
            } else {
                step1Tokens.add(token)
            }
            i++
        }

        // Step 2: Process Multiplication (×) and Division (÷)
        val step2Tokens = mutableListOf<String>()
        i = 0
        while (i < step1Tokens.size) {
            val token = step1Tokens[i]
            if (token == "×" || token == "÷") {
                if (step2Tokens.isEmpty() || i + 1 >= step1Tokens.size) {
                    throw IllegalArgumentException("Invalid expression")
                }
                val prev = step2Tokens.removeAt(step2Tokens.size - 1).toBigDecimalOrNull() ?: BigDecimal.ZERO
                val nextStr = step1Tokens[i + 1]
                val next = nextStr.toBigDecimalOrNull() ?: BigDecimal.ZERO

                val res = if (token == "×") {
                    prev.multiply(next)
                } else {
                    if (next.compareTo(BigDecimal.ZERO) == 0) {
                        throw ArithmeticException("Division by zero")
                    }
                    prev.divide(next, 10, RoundingMode.HALF_UP)
                }
                step2Tokens.add(res.stripTrailingZeros().toPlainString())
                i += 2
            } else {
                step2Tokens.add(token)
                i++
            }
        }

        // Step 3: Process Addition (+) and Subtraction (-)
        if (step2Tokens.isEmpty()) return BigDecimal.ZERO
        var result = step2Tokens[0].toBigDecimalOrNull() ?: BigDecimal.ZERO
        i = 1
        while (i < step2Tokens.size) {
            val op = step2Tokens[i]
            if (i + 1 >= step2Tokens.size) break
            val next = step2Tokens[i + 1].toBigDecimalOrNull() ?: BigDecimal.ZERO
            result = when (op) {
                "+" -> result.add(next)
                "-" -> result.subtract(next)
                else -> result
            }
            i += 2
        }

        return result
    }

    fun formatNumber(number: BigDecimal): String {
        val stripped = number.stripTrailingZeros()
        if (stripped.scale() <= 0) {
            return stripped.toBigInteger().toString()
        }

        // Format with maximum 8 decimal places
        val symbols = DecimalFormatSymbols(Locale.US)
        val df = DecimalFormat("#,##0.########", symbols)
        df.roundingMode = RoundingMode.HALF_UP
        return df.format(stripped)
    }

    fun formatNumberString(str: String): String {
        val bd = str.toBigDecimalOrNull() ?: return str
        return formatNumber(bd)
    }
}

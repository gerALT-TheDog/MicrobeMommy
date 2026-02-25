package com.example.microbemommy.util

import java.time.LocalDate
import java.time.format.DateTimeFormatter

// Calculate primary end date (7-14 days, default to 10 days)
fun calculateKombuchaPrimaryEndDate(startDate: String, days: Int = 10): String {
    return try {
        val formatter = DateTimeFormatter.ofPattern("MM/dd/yy")
        val start = LocalDate.parse(startDate, formatter)
        val end = start.plusDays(days.toLong())
        end.format(formatter)
    } catch (e: Exception) {
        startDate
    }
}

// Format weight for display
fun formatGrams(grams: Float): String {
    return String.format("%.0fg", grams)
}

// Format volume in liters for display
fun formatLiters(liters: Float): String {
    return String.format("%.1fL", liters)
}

// Format volume in ml for display
fun formatMl(ml: Int): String {
    return "${ml}ml"
}

// Common bottle sizes in ml
val commonBottleSizes = listOf(
    250 to "250ml (Small)",
    330 to "330ml (Standard)",
    500 to "500ml (Medium)",
    750 to "750ml (Wine)",
    1000 to "1L (Large)"
)
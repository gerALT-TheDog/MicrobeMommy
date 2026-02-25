package com.example.microbemommy.util

import java.time.LocalDate
import java.time.format.DateTimeFormatter

fun calculateEndDate(startDate: String, daysToAdd: Long): String {
    return try {
        val formatter = DateTimeFormatter.ofPattern("MM/dd/yy")
        val start = LocalDate.parse(startDate, formatter)
        val end = start.plusDays(daysToAdd)
        end.format(formatter)
    } catch (e: Exception) {
        startDate
    }
}

fun calculateMeadEndDate(startDate: String): String {
    return calculateEndDate(startDate, 60)
}

fun calculateLactoEndDate(startDate: String): String {
    return calculateEndDate(startDate, 7)
}

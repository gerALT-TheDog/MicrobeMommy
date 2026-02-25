package com.example.microbemommy.util

fun calculatePotentialAbv(originalGravity: Float): Float {
    return (originalGravity - 1.000f) * 131.25f
}

fun formatAbv(abv: Float): String {
    return String.format("%.1f%%", abv)
}

fun sliderToGravity(sliderValue: Float): Float {
    return 1.000f + (sliderValue / 1000f)
}

fun gravityToSlider(gravity: Float): Float {
    return ((gravity - 1.000f) * 1000f)
}

fun formatGravity(gravity: Float): String {
    return String.format("%.3f", gravity)
}
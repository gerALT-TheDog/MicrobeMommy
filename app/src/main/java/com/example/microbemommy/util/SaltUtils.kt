package com.example.microbemommy.util

fun sliderToSaltPercentage(sliderValue: Float): Float {
    return 0.02f + (sliderValue / 1000f)
}

fun saltPercentageToSlider(percentage: Float): Float {
    return ((percentage - 0.02f) * 1000f)
}

fun formatSaltPercentage(percentage: Float): String {
    return String.format("%.1f%%", percentage * 100)
}

fun calculateSaltWeight(weight: Float, saltPercentage: Float): Float {
    return weight * saltPercentage
}

fun formatWeight(weight: Float): String {
    return String.format("%.0fg", weight)
}
package com.example.microbemommy.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.microbemommy.util.*

@Composable
fun SaltPercentageSlider(
    saltPercentage: Float,
    weight: Float,
    onSaltPercentageChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    val saltWeight = calculateSaltWeight(weight, saltPercentage)

    Column(modifier = modifier) {
        Text(
            text = "Salt Percentage: ${formatSaltPercentage(saltPercentage)}",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
        if (weight > 0) {
            Text(
                text = "Salt needed: ${formatWeight(saltWeight)}",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Slider(
            value = saltPercentageToSlider(saltPercentage),
            onValueChange = { sliderValue ->
                onSaltPercentageChange(sliderToSaltPercentage(sliderValue))
            },
            valueRange = 0f..30f,
            steps = 29,  // 31 total values (0-30 inclusive, representing 2.0%-5.0%)
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "2.0%",
                fontSize = 12.sp,
                color = Color.Gray
            )
            Text(
                text = "5.0%",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}
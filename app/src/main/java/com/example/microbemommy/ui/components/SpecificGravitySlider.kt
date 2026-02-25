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
fun SpecificGravitySlider(
    gravity: Float,
    onGravityChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    val potentialAbv = calculatePotentialAbv(gravity)

    Column(modifier = modifier) {
        Text(
            text = "Original Gravity: ${formatGravity(gravity)}",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = "Potential ABV: ${formatAbv(potentialAbv)}",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.primary
        )

        Slider(
            value = gravityToSlider(gravity),
            onValueChange = { sliderValue ->
                onGravityChange(sliderToGravity(sliderValue))
            },
            valueRange = 0f..200f,
            steps = 199,
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "1.000",
                fontSize = 12.sp,
                color = Color.Gray
            )
            Text(
                text = "1.200",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}
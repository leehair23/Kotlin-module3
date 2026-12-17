package com.example.module_practice_3.ui_practice1_to_practice6.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val AppShapes = Shapes(
    small = RoundedCornerShape(16.dp),
    medium = RoundedCornerShape(
        topStart = 10.dp,
        topEnd = 40.dp,
        bottomStart = 40.dp,
        bottomEnd = 12.dp
    ),
    large = RoundedCornerShape(32.dp)
)

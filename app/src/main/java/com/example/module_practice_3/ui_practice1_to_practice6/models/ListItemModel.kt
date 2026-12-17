package com.example.module_practice_3.ui_practice1_to_practice6.models

import androidx.annotation.DrawableRes

data class ListItemModel(
    val id: Int,
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int
)

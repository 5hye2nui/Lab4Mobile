package com.example.lab4mobile.data

import androidx.annotation.DrawableRes

data class Place(
    val id: Int,
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int
)

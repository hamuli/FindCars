package com.example.findcares.cars

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class DataVisualization(
    @StringRes val stringResourceId: Int,  // text (car name)
    @DrawableRes val imageResourceId: Int,  // image drawable
    @DrawableRes val imageResourceId2: Int,  // image drawable
)

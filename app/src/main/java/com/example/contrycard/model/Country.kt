package com.example.contrycard.model

import androidx.annotation.StringRes

data class Country(
    val name: String,
    val capital: String,
    val code: String,
    val flagRes: Int,
    @StringRes val descriptionRes: Int
)

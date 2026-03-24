package com.example.contrycard.data

import com.example.contrycard.R
import com.example.contrycard.model.Country

class CountryDataSource {
    fun loadCountries(): List<Country> {
        return listOf(
            Country("Congo", "Brazzaville", "CG", R.drawable.congo, R.string.congo_desc),
            Country("France", "Paris", "FR", R.drawable.france, R.string.france_desc),
            Country("Belgique", "Bruxelles", "BE", R.drawable.belgique, R.string.belgium_desc),
            Country("Sénégal", "Dakar", "SN", R.drawable.senegal, R.string.senegal_desc),
            Country("Canada", "Ottawa", "CA", R.drawable.canada, R.string.canada_desc),
            Country("Maroc", "Rabat", "MA", R.drawable.maroc, R.string.maroc_desc),
            Country("Japon", "Tokyo", "JP", R.drawable.japan, R.string.japon_desc)
        )
    }
}

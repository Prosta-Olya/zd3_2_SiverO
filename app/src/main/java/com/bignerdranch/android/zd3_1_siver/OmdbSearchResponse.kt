package com.bignerdranch.android.zd3_1_siver

data class OmdbSearchResponse(
    val Search: List<Movie>?,
    val totalResults: String?,
    val Response: String?,
    val Error: String?
)
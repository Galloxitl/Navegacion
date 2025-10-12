package com.example.navigation.data

data class PerturbingDataResponse(
    val id: Int? = null,
    val text: String? = null
) {
    fun getData(): String {
        return text ?: "No data available"
    }
}

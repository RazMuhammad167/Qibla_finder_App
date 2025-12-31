package com.example.qiblafinderapp.models

data class Names99(

    val type: NameType,
    val arabic: String,
    val english: String,
    val urdu: String,
    val id: Int
)

enum class NameType {
    ALLAH,
    MUHAMMAD
}

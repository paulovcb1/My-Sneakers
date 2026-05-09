package com.example.sneakervault.model

data class Sneaker(
    val id: Int = 0,
    val modelo: String,
    val marca: String,
    val preco: Double,
    val tamanho: String,
    val naWishlist: Boolean = false
)

package com.example.zd5_2.data

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,          // Доп. поле: Цена
    val weight: String,         // Доп. поле: Вес/Объем
    val manufacturer: String,   // Доп. поле: Производитель
    val expirationDays: Int     // Доп. поле: Срок годности
)
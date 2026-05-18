package com.jenugroup.app.data.remote

data class Product(
    val id: String,
    val name: String,
    val description: String,
    val pricePerKg: Double,
    val imageUrl: String,
    val rating: Double,
    val isAvailable: Boolean
)

data class CartItem(
    val product: Product,
    var quantity: Int
)

data class Order(
    val orderId: String,
    val items: List<CartItem>,
    val totalAmount: Double,
    val status: String, // "Processing", "Shipped", "Delivered"
    val date: Long
)

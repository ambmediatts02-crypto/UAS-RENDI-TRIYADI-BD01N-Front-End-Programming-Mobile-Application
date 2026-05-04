package com.rendi.renditriyadi_produk_app.data

data class Product(
    val id: Int = 0,
    val productCode: String,
    val productName: String,
    val productType: String,
    val productSize: String,
    val qty: Int,
    val price: Double,
    val pic: String
)

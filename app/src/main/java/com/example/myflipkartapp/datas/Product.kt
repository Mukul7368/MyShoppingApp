package com.example.myflipkartapp.datas

import com.google.gson.annotations.SerializedName

data class Product(
    @SerializedName("products")
    val product: List<ProductItems> = emptyList(),
    val total: Int = 0,
    val skip: Int = 0,
    val limit: Int = 0
)

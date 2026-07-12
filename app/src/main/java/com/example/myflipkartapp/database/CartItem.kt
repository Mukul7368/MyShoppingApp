package com.example.myflipkartapp.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
class CartItem(
    @field:PrimaryKey var productId: Int,
    var title: String,
    var description: String,
    var brand: String,
    var category: String,
    var price: Double,
    var discountPercentage: Double,
    var rating: Double,
    var stock: Int,
    var availabilityStatus: String,
    var thumbnail: String,
    var shippingInformation: String,
    var returnPolicy: String,
    var warrantyInformation: String,
    var sku: String,
    var minimumOrderQuantity: Int,
    var weight: Int,
    var dimensionsJson: String,
    var tagsJson: String,
    var reviewsJson: String,
    var imagesJson: String,
    var barcode: String,
    var createdAt: String,
    var updatedAt: String,
    var qrCode: String,
    var quantity: Int,
    var addedAt: Long
)
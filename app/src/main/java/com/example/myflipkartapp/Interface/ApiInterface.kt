package com.example.myflipkartapp.Interface

import com.example.myflipkartapp.datas.Product
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiInterface {

    @GET("products")
    suspend fun getProducts(
        @Query("limit") limit: Int,
        @Query("skip") skip: Int
    ): Product
}
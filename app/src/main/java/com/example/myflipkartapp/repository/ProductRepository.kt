package com.example.myflipkartapp.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.myflipkartapp.Network.RetrofitClient
import com.example.myflipkartapp.datas.ProductItems
import kotlinx.coroutines.flow.Flow

class ProductRepository {

    fun getProductsPager(pageSize: Int = 10): Flow<PagingData<ProductItems>> {
        return Pager(
            config = PagingConfig(
                pageSize = pageSize,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { ProductPagingSource(RetrofitClient.apiInterface) }
        ).flow
    }
}

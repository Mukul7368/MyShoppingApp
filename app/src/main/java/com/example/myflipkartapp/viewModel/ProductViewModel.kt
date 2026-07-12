package com.example.myflipkartapp.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.myflipkartapp.repository.ProductRepository
import com.example.myflipkartapp.datas.ProductItems
import kotlinx.coroutines.flow.Flow

class ProductViewModel(val productRepo: ProductRepository): ViewModel() {
    val products: Flow<PagingData<ProductItems>> =
        productRepo.getProductsPager().cachedIn(viewModelScope)

}
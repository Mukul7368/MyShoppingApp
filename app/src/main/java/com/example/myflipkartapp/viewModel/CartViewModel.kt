package com.example.myflipkartapp.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.asLiveData
import com.example.myflipkartapp.database.AppDatabase

class CartViewModel(application: Application) : AndroidViewModel(application) {

    private val cartDao = AppDatabase.getDatabase(application).cartDao()

    val cartItems = cartDao?.getAllItems()?.asLiveData()
}

package com.example.nsda_project_1

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nsda_project_1.ApiClient.apiService
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {
    private val _products = MutableLiveData<List<productmodel>>()
    val products: LiveData<List<productmodel>> get() = _products

    init {

            fetchProducts()

    }

   fun fetchProducts() {
       viewModelScope.launch {
           try {
               val response = apiService.getproductdata()
               _products.postValue(response)
           } catch (e: Exception) {
               // Handle error appropriately
           }
       }
   }
}
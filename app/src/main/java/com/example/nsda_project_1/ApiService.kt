package com.example.nsda_project_1

import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    @GET("products")
    suspend fun getproductdata(): List<productmodel>
}
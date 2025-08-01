package com.unit_testing.api

import com.unit_testing.model.Product
import retrofit2.Response
import retrofit2.http.GET

interface ProductsAPI {

    @GET("/products")
    suspend fun getProducts() : Response<List<Product>>
}
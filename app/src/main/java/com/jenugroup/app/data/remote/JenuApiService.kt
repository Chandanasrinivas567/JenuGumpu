package com.jenugroup.app.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.Response

interface JenuApiService {

    @GET("products")
    suspend fun getProducts(): Response<List<Product>>

    @GET("products/{id}")
    suspend fun getProductDetails(@Path("id") id: String): Response<Product>
}

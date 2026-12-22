package com.example.myprojectsportfolio.projects.products

import retrofit2.http.GET

interface ApiService {
    @GET("products")
    suspend fun getProducts(): ProductsResponse
}

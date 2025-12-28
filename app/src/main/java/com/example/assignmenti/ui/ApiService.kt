package com.example.assignmenti.ui

import com.example.assignmenti.Data.USER
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

// https://raw.githubusercontent.com/android-assesment/profile/refs/heads/main/data.json'
private const val Base_URL="https://raw.githubusercontent.com"

private val retrofit = Retrofit.Builder()
    .addConverterFactory(GsonConverterFactory.create())
    .baseUrl(Base_URL)
    .build()

interface ApiInterface{
    @GET("/android-assesment/profile/refs/heads/main/data.json")
    suspend fun fetchData(): USER
// full url --> https://training-uploads.internshala.com/android/grocery_delivery_app/items.json
}

object RetroFitInsatnce
{ // endpoitn -> /posts/1/comments
    val holdobject:ApiInterface by lazy { retrofit.create(ApiInterface::class.java) }
}
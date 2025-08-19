package com.example.login.network // Make sure this package name is correct!

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    // ⚠️ IMPORTANT: Replace this with your actual backend server address.
    // It MUST end with a forward slash "/".
    private const val BASE_URL = "http://10.0.2.2:3000/" // 10.0.2.2 is special address for Android emulator to connect to your computer's localhost

    // This creates a logger to see network request details in the Logcat, which is great for debugging.
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    // This is the network client that will be used by Retrofit.
    private val client = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    // This is the lazy-initialized Retrofit instance.
    // "lazy" means it will only be created the very first time it's needed.
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create()) // Uses Gson to convert JSON to Kotlin objects
            .build()
    }

    // This is the public property that your ViewModel will use to make API calls.
    val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}
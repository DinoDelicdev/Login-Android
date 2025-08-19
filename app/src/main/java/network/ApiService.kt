package com.example.login.network // Make sure this package name is correct!

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    // The @POST annotation tells Retrofit to make a POST request.
    // The string "/api/auth/login" is the specific endpoint path.
    @POST("/api/auth/login")
    suspend fun login(
        // The @Body annotation tells Retrofit to use the LoginRequest object
        // as the JSON body of the POST request.
        @Body request: LoginRequest
    ): Response<LoginResponse> // The function will return a LoginResponse object.
    // Wrapping it in Response<> gives us access to status codes.
}
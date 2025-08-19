package com.example.login.network // Make sure this package name is correct!

// This class represents the JSON object you send TO the server.
// The variable names (email, password) must match the JSON keys exactly.
data class LoginRequest(
    val email: String,
    val password: String
)

// This class represents a successful JSON response FROM the server.
data class LoginResponse(
    val message: String,
    val token: String
)

// This class represents an error JSON response FROM the server.
data class ErrorResponse(
    val type: String,
    val error: String
)
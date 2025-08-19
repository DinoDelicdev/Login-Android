package com.example.login // Make sure this package name is correct

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.login.network.LoginRequest // Assuming models are in the network package
import com.example.login.network.RetrofitClient // <-- ADD THIS LINE
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.regex.Pattern

// Represents the entire state of the login screen
data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    val isLoading: Boolean = false,
    val loginSuccess: Boolean = false
)

class LoginViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    // This line will now work because of the import
    private val apiService = RetrofitClient.apiService

    fun onEmailChanged(email: String) {
        _uiState.update { it.copy(email = email, emailError = null) }
    }

    fun onPasswordChanged(password: String) {
        _uiState.update { it.copy(password = password, passwordError = null) }
    }

    fun handleLogin() {
        if (!validateInputs()) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                val response = apiService.login(
                    LoginRequest(email = _uiState.value.email, password = _uiState.value.password)
                )

                if (response.isSuccessful) {
                    val token = response.body()?.token
                    // TODO: Save the token securely
                    _uiState.update { it.copy(isLoading = false, loginSuccess = true) }
                } else {
                    // Handle API error
                    val errorBody = response.errorBody()?.string()
                    // TODO: Parse errorBody to ErrorResponse and set specific error messages
                    _uiState.update { it.copy(passwordError = "Invalid credentials", isLoading = false) }
                }
            } catch (e: Exception) {
                // Handle network error
                _uiState.update { it.copy(passwordError = "Network error", isLoading = false) }
            }
        }
    }

    private fun validateInputs(): Boolean {
        val email = _uiState.value.email
        val password = _uiState.value.password
        val isEmailValid = android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
        val isPasswordValid = password.length >= 6

        if (!isEmailValid) {
            _uiState.update { it.copy(emailError = "Uneseni email nije u pravom formatu") }
        }
        if (!isPasswordValid) {
            _uiState.update { it.copy(passwordError = "Šifra mora biti duga najmanje 6 karaktera") }
        }

        return isEmailValid && isPasswordValid
    }
}
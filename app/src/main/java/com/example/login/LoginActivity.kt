package com.example.login

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.lifecycleScope
import com.example.login.databinding.ActivityLoginBinding // Ensure this import is correct
import kotlinx.coroutines.launch
import com.example.login.LoginViewModel

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
        observeUiState()
    }

    private fun setupListeners() {
        // FIX: Add 'binding.' before each view ID
        binding.emailEditText.addTextChangedListener {
            viewModel.onEmailChanged(it.toString())
        }

        // FIX: Add 'binding.'
        binding.passwordEditText.addTextChangedListener {
            viewModel.onPasswordChanged(it.toString())
        }

        // FIX: Add 'binding.'
        binding.loginButton.setOnClickListener {
            viewModel.handleLogin()
        }

        // FIX: Add 'binding.'
        binding.registerButton.setOnClickListener {
            // val intent = Intent(this, RegisterActivity::class.java)
            // startActivity(intent)
        }
    }

    private fun observeUiState() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                // Update UI based on state
                // FIX: Add 'binding.'
                binding.loginButton.isEnabled = !state.isLoading

                // FIX: Add 'binding.'
                binding.emailInputLayout.error = state.emailError
                // FIX: Add 'binding.'
                binding.passwordInputLayout.error = state.passwordError

                if (state.loginSuccess) {
                    Toast.makeText(this@LoginActivity, "Login Successful!", Toast.LENGTH_SHORT).show()
                    // Navigate to the main screen
                    // val intent = Intent(this@LoginActivity, MainActivity::class.java)
                    // startActivity(intent)
                    // finish()
                }
            }
        }
    }
}
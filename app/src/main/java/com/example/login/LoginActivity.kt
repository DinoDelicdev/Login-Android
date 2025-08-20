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

        binding.emailEditText.addTextChangedListener {
            viewModel.onEmailChanged(it.toString())
        }


        binding.passwordEditText.addTextChangedListener {
            viewModel.onPasswordChanged(it.toString())
        }


        binding.loginButton.setOnClickListener {
            viewModel.handleLogin()
        }


        binding.registerButton.setOnClickListener {

        }
    }

    private fun observeUiState() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->

                binding.loginButton.isEnabled = !state.isLoading


                binding.emailInputLayout.error = state.emailError

                binding.passwordInputLayout.error = state.passwordError

                if (state.loginSuccess) {
                    Toast.makeText(this@LoginActivity, "Login Successful!", Toast.LENGTH_SHORT).show()

                }
            }
        }
    }
}
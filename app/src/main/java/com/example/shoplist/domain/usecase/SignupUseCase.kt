package com.example.shoplist.domain.usecase

import com.example.shoplist.domain.repository.AuthRepository
import com.example.shoplist.util.result.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.regex.Pattern
import javax.inject.Inject

class SignupUseCase  @Inject constructor(
    private val repository: AuthRepository
) {

    suspend operator fun invoke(
        name: String,
        email: String,
        password: String
    ): Result<String> = withContext(Dispatchers.Default) {

        // 1️ Name validation
        if (name.isBlank()) {
            return@withContext Result.Failure("Name cannot be empty")
        }

        if (name.length < 2) {
            return@withContext Result.Failure("Name must be at least 2 characters")
        }

        // 2️ Email validation
        if (email.isBlank()) {
            return@withContext Result.Failure("Email cannot be empty")
        }

        if (!isValidEmail(email)) {
            return@withContext Result.Failure("Invalid email format")
        }

        // 3️ Password validation
        if (password.isBlank()) {
            return@withContext Result.Failure("Password cannot be empty")
        }

        if (password.length < 6) {
            return@withContext Result.Failure("Password must be at least 6 characters")
        }

        if (password.contains(" ")) {
            return@withContext Result.Failure("Password cannot contain spaces")
        }



        // 5️ Repository call
        return@withContext try {
            repository.signup(
                name = name.trim(),
                email = email.trim(),
                password = password
            )
        } catch (e: Exception) {
            Result.Failure(
                message = e.message ?: "Signup failed"
            )
        }
    }

    // Email regex (production safe)
    private fun isValidEmail(email: String): Boolean {
        val emailRegex =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
        return Pattern.compile(emailRegex).matcher(email).matches()
    }
}

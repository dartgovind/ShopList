package com.example.shoplist.domain.usecase

import com.example.shoplist.domain.repository.AuthRepository
import com.example.shoplist.util.result.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.regex.Pattern
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
) {

    suspend operator fun invoke(
        email: String,
        password: String
    ): Result<String> = withContext(Dispatchers.Default) {

        // 1 Email validation
        if (email.isBlank()) {
            return@withContext Result.Failure("Email cannot be empty")
        }

        if (!isValidEmail(email)) {
            return@withContext Result.Failure("Invalid email format")
        }

        // 2 Password validation
        if (password.isBlank()) {
            return@withContext Result.Failure("Password cannot be empty")
        }

        if (password.length < 6) {
            return@withContext Result.Failure("Password must be at least 6 characters")
        }

        // 3️ Business rule (example)
        if (password.contains(" ")) {
            return@withContext Result.Failure("Password cannot contain spaces")
        }

        // 4️ Repository call
        return@withContext try {
            repository.login(email.trim(), password)
        } catch (e: Exception) {
            Result.Failure(
                message = e.message ?: "Something went wrong"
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

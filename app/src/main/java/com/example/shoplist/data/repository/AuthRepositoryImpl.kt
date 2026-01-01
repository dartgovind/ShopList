package com.example.shoplist.data.repository

import com.example.shoplist.domain.repository.AuthRepository
import com.example.shoplist.util.result.Result
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import kotlinx.coroutines.tasks.await

class AuthRepositoryImpl(
    private val firebaseAuth: FirebaseAuth
) : AuthRepository {

    override suspend fun login(
        email: String,
        password: String
    ): Result<String> {
        return try {
            val result = firebaseAuth
                .signInWithEmailAndPassword(email, password)
                .await()

            val uid = result.user?.uid
                ?: return Result.Failure("UID not found")

            Result.Success(uid)

        } catch (e: FirebaseAuthException) {
            Result.Failure(mapFirebaseError(e))
        } catch (e: Exception) {
            Result.Failure("Login failed. Please try again.")
        }
    }

    override suspend fun signup(
        name: String,
        email: String,
        password: String
    ): Result<String> {
        return try {
            val result = firebaseAuth
                .createUserWithEmailAndPassword(email, password)
                .await()

            val uid = result.user?.uid
                ?: return Result.Failure("UID not found")

            Result.Success(uid)

        } catch (e: FirebaseAuthException) {
            Result.Failure(mapFirebaseError(e))
        } catch (e: Exception) {
            Result.Failure("Signup failed. Please try again.")
        }
    }

    // Centralized Firebase error mapping
    private fun mapFirebaseError(e: FirebaseAuthException): String {
        return when (e.errorCode) {
            "ERROR_INVALID_EMAIL" -> "Invalid email address"
            "ERROR_USER_NOT_FOUND" -> "User not found"
            "ERROR_WRONG_PASSWORD" -> "Incorrect password"
            "ERROR_EMAIL_ALREADY_IN_USE" -> "Email already registered"
            "ERROR_WEAK_PASSWORD" -> "Password is too weak"
            else -> "Authentication error. Please try again."
        }
    }
}

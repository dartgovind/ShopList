package com.example.shoplist.domain.usecase

import com.example.shoplist.domain.repository.UserPreferencesRepository
import jakarta.inject.Inject

class SetUserPreferencesUseCase   @Inject constructor(
    private val userPreferencesRepository: UserPreferencesRepository
) {

    suspend fun setFirstTimeLogin(isFirstTime: Boolean) {
        userPreferencesRepository.setFirstTimeLogin(isFirstTime)
    }

    suspend fun setLoggedIn(isLoggedIn: Boolean) {
        userPreferencesRepository.setLoggedIn(isLoggedIn)
    }
}

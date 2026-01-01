package com.example.shoplist.presentation.auth.userPreferanceViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoplist.domain.model.UserPreferencesState
import com.example.shoplist.domain.usecase.GetUserPreferencesUseCase
import com.example.shoplist.domain.usecase.SetUserPreferencesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserPreferencesViewModel @Inject constructor(
    private val getUserPreferencesUseCase: GetUserPreferencesUseCase,
    private val setUserPreferencesUseCase: SetUserPreferencesUseCase
) : ViewModel() {
    
    private val _state = MutableStateFlow(UserPreferencesState())
    val state: StateFlow<UserPreferencesState> = _state.asStateFlow()
    
    init {
        observeUserPreferences()
    }
    
    private fun observeUserPreferences() {
        viewModelScope.launch {
            combine(
                getUserPreferencesUseCase.isFirstTimeLogin(), // false
                getUserPreferencesUseCase.isLoggedIn() // true
            ) { isFirstTime, isLoggedIn ->
                UserPreferencesState(
                    isFirstTimeLogin = isFirstTime,
                    isLoggedIn = isLoggedIn,
                    isLoading = false
                )
            }.collect { newState ->
                _state.value = newState
            }
        }
    }
    // Setter Functions yaha add karo
    fun setLoggedIn(isLoggedIn: Boolean) {
        viewModelScope.launch {
            setUserPreferencesUseCase.setLoggedIn(isLoggedIn)
        }
    }

    fun setFirstTimeLogin(isFirstTime: Boolean) {
        viewModelScope.launch {
            setUserPreferencesUseCase.setFirstTimeLogin(isFirstTime)
        }
    }


}

package com.example.shoplist.presentation.auth.authViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoplist.domain.usecase.LoginUseCase
import com.example.shoplist.domain.usecase.SignupUseCase
import com.example.shoplist.util.result.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val signupUseCase: SignupUseCase
) : ViewModel() {

    private val _authState = MutableStateFlow<Result<String>>(Result.Idle)
    val authState: StateFlow<Result<String>> = _authState

    //----------------------Login--------------------------------
    fun login(email: String, password: String) {
        _authState.value = Result.Loading

        viewModelScope.launch {
            val result = loginUseCase(email, password)
            _authState.value = result
        }
    }

    //---------------------Signup--------------------------------
    fun signup(
        name: String,
        email: String,
        password: String,
    ) {
        _authState.value = Result.Loading

        viewModelScope.launch {
            val result = signupUseCase(
                name = name,
                email = email,
                password = password
            )
            _authState.value = result
        }
    }

    //-----------------Reset state--------------------------------
    fun resetState() {
        _authState.value = Result.Idle
    }
    fun setError(message: String) {
        _authState.value = Result.Failure(message)
    }

}

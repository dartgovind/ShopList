package com.example.shoplist.domain.repository

import com.example.shoplist.util.result.Result

interface AuthRepository {
    suspend fun login(email:String,password:String): Result<String>
    suspend fun signup(name:String,email:String,password:String): Result<String>
}
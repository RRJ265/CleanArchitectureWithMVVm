package com.example.cleanarchitecturewithmvvm.data

import com.example.cleanarchitecturewithmvvm.domain.models.User
import com.example.cleanarchitecturewithmvvm.network.ApiService

class UserRemoteDataSourceImpl(private val apiService: ApiService) : UserRemoteDataSource {
    override suspend fun getUsers(): List<User> = apiService.getUsers()
}


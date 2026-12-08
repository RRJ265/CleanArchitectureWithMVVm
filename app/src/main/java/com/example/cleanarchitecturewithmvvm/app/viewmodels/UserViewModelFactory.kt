package com.example.cleanarchitecturewithmvvm.app.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.cleanarchitecturewithmvvm.data.UserRemoteDataSourceImpl
import com.example.cleanarchitecturewithmvvm.data.UserRepositoryImpl
import com.example.cleanarchitecturewithmvvm.domain.usecases.UserUseCaseImpl
import com.example.cleanarchitecturewithmvvm.network.RetrofitBuilder

/**
 * Composition root: builds the object graph (network -> data source -> repository -> use case)
 * and hands the use case to the ViewModel.
 */
class UserViewModelFactory : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val remoteDataSource = UserRemoteDataSourceImpl(RetrofitBuilder.apiService)
        val repository = UserRepositoryImpl(remoteDataSource)
        val useCase = UserUseCaseImpl(repository)
        return UserViewModel(useCase) as T
    }
}


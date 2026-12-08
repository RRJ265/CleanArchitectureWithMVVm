package com.example.cleanarchitecturewithmvvm

import com.example.cleanarchitecturewithmvvm.data.UserRemoteDataSource
import com.example.cleanarchitecturewithmvvm.data.UserRepositoryImpl
import com.example.cleanarchitecturewithmvvm.domain.models.User
import com.example.cleanarchitecturewithmvvm.domain.usecases.UserUseCaseImpl
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Shows the benefit of the layering: the use case and repository are tested
 * with a fake data source, with no Android framework or network involved.
 */
class UserUseCaseTest {

    private val users = listOf(
        User(id = 1, name = "Asha", email = "asha@example.com"),
        User(id = 2, name = "Ravi", email = "ravi@example.com")
    )

    private val fakeRemote = object : UserRemoteDataSource {
        override suspend fun getUsers(): List<User> = users
    }

    @Test
    fun `use case returns users provided by the data source`() = runBlocking {
        val useCase = UserUseCaseImpl(UserRepositoryImpl(fakeRemote))

        assertEquals(users, useCase.getUsers())
    }
}


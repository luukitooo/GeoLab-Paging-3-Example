package ge.luukitoo.pagingdemo.data.repository

import ge.luukitoo.pagingdemo.data.remote.model.FakeUser
import kotlinx.coroutines.delay
import java.util.UUID

class AuthRepository {

    suspend fun login(email: String, password: String): Result<String> {
        delay(1000L)
        return if (email != FakeUser.CORRECT_EMAIL || password != FakeUser.CORRECT_PASSWORD) {
            Result.failure(Exception("Wrong credentials!"))
        } else {
            Result.success(UUID.randomUUID().toString())
        }
    }
}

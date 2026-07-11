package ge.luukitoo.pagingdemo.domain.usecase

import android.util.Patterns
import ge.luukitoo.pagingdemo.data.repository.AuthRepository

class LoginUseCase(
    private val authRepository: AuthRepository,
) {
    suspend fun execute(email: String, password: String): Result<String> {
        if (email.isBlank() || password.isBlank()) {
            return Result.failure(LoginException.EmptyFields())
        }
        if (!isEmailValid(email)) {
            return Result.failure(LoginException.InvalidEmail())
        }
        return authRepository.login(email, password)
    }

    private fun isEmailValid(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}

sealed interface LoginException {
    class EmptyFields : Exception("Please enter something!")
    class InvalidEmail : Exception("Email format is invalid!")
}

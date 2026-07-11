package ge.luukitoo.pagingdemo.presentation.screen.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ge.luukitoo.pagingdemo.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    val email = MutableStateFlow("")
    val password = MutableStateFlow("")
    val goToCharactersList = MutableSharedFlow<Unit>()
    val showError = MutableSharedFlow<Throwable>()

    fun onEmailChange(newValue: String) {
        email.value = newValue
    }

    fun onPasswordChange(newValue: String) {
        password.value = newValue
    }

    fun onContinueClick() = viewModelScope.launch {
        loginUseCase.execute(email.value, password.value).apply {
            onSuccess { goToCharactersList.emit(Unit) }
            onFailure { showError.emit(it) }
        }
    }
}

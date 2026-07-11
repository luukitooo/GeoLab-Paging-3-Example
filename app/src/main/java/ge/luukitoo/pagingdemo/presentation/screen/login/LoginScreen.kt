package ge.luukitoo.pagingdemo.presentation.screen.login

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import ge.luukitoo.pagingdemo.data.repository.AuthRepository
import ge.luukitoo.pagingdemo.domain.usecase.LoginUseCase

@Composable
fun LoginScreen(
    onGoToCharactersList: () -> Unit,
    viewModel: LoginViewModel = viewModel {
        val repository = AuthRepository()
        val loginUseCase = LoginUseCase(repository)
        LoginViewModel(loginUseCase)
    }
) {
    val context = LocalContext.current
    val email by viewModel.email.collectAsStateWithLifecycle()
    val password by viewModel.password.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.goToCharactersList.collect {
            onGoToCharactersList()
        }
    }

    LaunchedEffect(Unit) {
        viewModel.showError.collect { exception ->
            Toast.makeText(context, exception.message.orEmpty(), Toast.LENGTH_SHORT).show()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(32.dp)
            .imePadding(),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Login",
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 26.sp
        )
        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = email,
            onValueChange = viewModel::onEmailChange,
            label = { Text(text = "Email") }
        )
        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = password,
            onValueChange = viewModel::onPasswordChange,
            label = { Text(text = "Password") }
        )
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(TextFieldDefaults.MinHeight),
            onClick = viewModel::onContinueClick,
            shape = RoundedCornerShape(4.dp)
        ) {
            Text(text = "Continue")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() {
    LoginScreen(
        onGoToCharactersList = { }
    )
}
package ge.luukitoo.pagingdemo.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import ge.luukitoo.pagingdemo.presentation.screen.charactersList.CharactersListScreen
import ge.luukitoo.pagingdemo.presentation.screen.login.LoginScreen

@Composable
fun MainNavDisplay() {
    val backstack = rememberNavBackStack(LoginDestination)
    NavDisplay(
        backStack = backstack,
        entryProvider = entryProvider {
            entry<LoginDestination> {
                LoginScreen(
                    onGoToCharactersList = {
                        backstack.add(CharactersListDestination)
                    }
                )
            }
            entry<CharactersListDestination> {
                CharactersListScreen()
            }
        }
    )
}

package ge.luukitoo.pagingdemo.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ge.luukitoo.pagingdemo.presentation.navigation.MainNavDisplay
import ge.luukitoo.pagingdemo.presentation.screen.charactersList.CharactersListScreen
import ge.luukitoo.pagingdemo.presentation.ui.theme.PagingDemoTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PagingDemoTheme {
                MainNavDisplay()
            }
        }
    }
}

package ge.luukitoo.pagingdemo.presentation.screen.charactersList

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.NonRestartableComposable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.paging.compose.collectAsLazyPagingItems
import coil3.compose.AsyncImage
import ge.luukitoo.pagingdemo.data.RetrofitInstance
import ge.luukitoo.pagingdemo.data.remote.model.CharactersList
import ge.luukitoo.pagingdemo.data.repository.CharactersRepository
import ge.luukitoo.pagingdemo.domain.usecase.GetCharactersListUseCase
import ge.luukitoo.pagingdemo.presentation.extension.appendedPagingDecoration

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersListScreen(
    viewModel: CharactersListViewModel = viewModel {
        val service = RetrofitInstance.createCharactersService()
        val charactersRepository = CharactersRepository(service)
        val getCharactersListUseCase = GetCharactersListUseCase(charactersRepository)
        CharactersListViewModel(getCharactersListUseCase)
    }
) {
    val charactersList = viewModel.characters.collectAsLazyPagingItems()
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = "Characters") }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(16.dp)
        ) {
            items(charactersList.itemCount) { itemIndex ->
                CharacterItem(character = charactersList[itemIndex])
            }
            appendedPagingDecoration(
                lazyPagingItems = charactersList,
                appendedLoader = { PageLoader() },
                loadError = { PageLoadError(onRetry = charactersList::retry) }
            )
        }
    }
}

@Composable
private fun CharacterItem(
    character: CharactersList.Character?,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AsyncImage(
                modifier = Modifier.size(80.dp),
                model = character?.image,
                contentDescription = null
            )
            Text(
                text = character?.name.orEmpty(),
                fontSize = 24.sp
            )
        }
    }
}

@NonRestartableComposable
@Composable
private fun PageLoadError(
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Something went wrong!")
        Button(
            onClick = onRetry,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.errorContainer,
                contentColor = MaterialTheme.colorScheme.onErrorContainer
            )
        ) {
            Text(text = "Retry")
        }
    }
}

@NonRestartableComposable
@Composable
private fun PageLoader(modifier: Modifier = Modifier) {
    CircularProgressIndicator(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentWidth()
            .padding(16.dp)
    )
}

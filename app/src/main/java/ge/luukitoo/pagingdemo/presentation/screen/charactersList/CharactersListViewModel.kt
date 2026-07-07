package ge.luukitoo.pagingdemo.presentation.screen.charactersList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import ge.luukitoo.pagingdemo.data.repository.CharactersRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

class CharactersListViewModel(
    private val repository: CharactersRepository
) : ViewModel() {

    val characters = repository.getPagedCharacters().cachedIn(viewModelScope)
}

package ge.luukitoo.pagingdemo.domain.usecase

import androidx.paging.PagingData
import ge.luukitoo.pagingdemo.data.remote.model.CharactersList
import ge.luukitoo.pagingdemo.data.repository.CharactersRepository
import kotlinx.coroutines.flow.Flow

class GetCharactersListUseCase(
    private val charactersRepository: CharactersRepository
) {
    fun execute(): Flow<PagingData<CharactersList.Character>> {
        return charactersRepository.getPagedCharacters()
    }
}

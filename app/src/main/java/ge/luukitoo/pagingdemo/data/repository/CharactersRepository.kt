package ge.luukitoo.pagingdemo.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import ge.luukitoo.pagingdemo.data.remote.dataSource.CharactersPagingSource
import ge.luukitoo.pagingdemo.data.remote.model.CharactersList
import ge.luukitoo.pagingdemo.data.remote.service.CharactersService
import kotlinx.coroutines.flow.Flow

class CharactersRepository(val service: CharactersService) {

    // Single api call
    suspend fun getCharacters(page: Int): Result<CharactersList> {
        return runCatching { service.getCharacters(page) }
    }

    // Paging
    fun getPagedCharacters(): Flow<PagingData<CharactersList.Character>> {
        return Pager(
            config = PagingConfig(pageSize = 20, prefetchDistance = 1),
            pagingSourceFactory = { CharactersPagingSource(service) }
        ).flow
    }
}

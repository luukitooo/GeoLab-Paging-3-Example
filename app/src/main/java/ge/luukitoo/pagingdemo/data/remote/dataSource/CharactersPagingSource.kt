package ge.luukitoo.pagingdemo.data.remote.dataSource

import androidx.paging.PagingSource
import androidx.paging.PagingState
import ge.luukitoo.pagingdemo.data.remote.model.CharactersList.Character
import ge.luukitoo.pagingdemo.data.remote.service.CharactersService

class CharactersPagingSource(private val service: CharactersService) : PagingSource<Int, Character>() {

    override fun getRefreshKey(state: PagingState<Int, Character>) = state.anchorPosition

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Character> {
        val page = params.key ?: 1
        return runCatching { service.getCharacters(page) }.fold(
            onSuccess = { charactersData ->
                LoadResult.Page(
                    data = charactersData.results,
                    prevKey = null,
                    nextKey = if (page == charactersData.info.pages) null else page + 1
                )
            },
            onFailure = { LoadResult.Error(it) }
        )
    }
}

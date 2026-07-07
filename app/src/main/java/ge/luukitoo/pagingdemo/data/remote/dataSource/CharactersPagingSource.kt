package ge.luukitoo.pagingdemo.data.remote.dataSource

import androidx.paging.PagingSource
import androidx.paging.PagingState
import ge.luukitoo.pagingdemo.data.remote.model.CharactersList
import ge.luukitoo.pagingdemo.data.remote.service.CharactersService

class CharactersPagingSource(private val service: CharactersService) : PagingSource<Int, CharactersList.Character>() {

    override fun getRefreshKey(state: PagingState<Int, CharactersList.Character>) = null

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, CharactersList.Character> {
        val currentPage = params.key ?: 1
        val charactersResult = runCatching { service.getCharacters(currentPage) }
        return if (charactersResult.isSuccess) {
            val charactersData = charactersResult.getOrNull()
            LoadResult.Page(
                data = charactersData?.results ?: emptyList(),
                prevKey = null,
                nextKey = if (currentPage == charactersData?.info?.pages) null else currentPage.inc()
            )
        } else {
            LoadResult.Error(charactersResult.exceptionOrNull() ?: Exception())
        }
    }
}

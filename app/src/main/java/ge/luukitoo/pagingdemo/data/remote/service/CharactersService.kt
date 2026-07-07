package ge.luukitoo.pagingdemo.data.remote.service

import ge.luukitoo.pagingdemo.data.remote.model.CharactersList
import retrofit2.http.GET
import retrofit2.http.Query

interface CharactersService {

    @GET("/api/character")
    suspend fun getCharacters(
        @Query("page") page: Int
    ): CharactersList
}

package ge.luukitoo.pagingdemo.data

import ge.luukitoo.pagingdemo.data.remote.service.CharactersService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    fun createRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://rickandmortyapi.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    fun createCharactersService(): CharactersService {
        return createRetrofit().create(CharactersService::class.java)
    }
}

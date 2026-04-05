package pnm.empatd.myhero

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface HeroService {

    @GET(value = "/api/heroes")
    fun getHeroes(): Call<List<Hero>>

    @GET(value = "/api/heroes")
    fun getHeroesByName(@Query(value = "q")query: String): List<Hero>
}

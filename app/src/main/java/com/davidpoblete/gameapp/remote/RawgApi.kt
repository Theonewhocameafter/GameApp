package com.davidpoblete.gameapp.remote

import com.davidpoblete.gameapp.model.Game
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RawgApi {

    @GET("games")
    suspend fun games(
        @Query("ordering") ordering: String = "-rating"
    ) : GameResponse

    @GET("games/{id}")
    suspend fun gameDetail(
        @Path("id") gameId: Long
    ): RemoteGame


}

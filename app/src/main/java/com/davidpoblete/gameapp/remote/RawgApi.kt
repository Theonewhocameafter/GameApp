package com.davidpoblete.gameapp.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface RawgApi {

    @GET("/games")
    suspend fun games(
        @Query("ordering") ordering: String = "-rating"
    ) : GameResponse

}

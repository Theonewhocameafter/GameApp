package com.davidpoblete.gameapp.repository

import com.davidpoblete.gameapp.model.Game
import com.davidpoblete.gameapp.remote.RawgApi
import com.davidpoblete.gameapp.remote.RetrofitClient

internal class GamesRepository (
    private val api: RawgApi = RetrofitClient.service
){

    suspend fun fetchGames() : List<Game>{

        return api.games().results.map { game ->
            Game(
                id = game.id,
                slug = game.slug,
                name = game.name,
                released = game.released,
                backgroundImage = game.backgroundImage,
                rating = game.rating
            )
        }
    }
}
package com.davidpoblete.gameapp.remote

import kotlinx.serialization.Serializable

@Serializable
data class GameResponse (
    val results : List<RemoteGame>
)
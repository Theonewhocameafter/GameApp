package com.davidpoblete.gameapp.remote

import kotlinx.serialization.Serializable

@Serializable
data class TmbdGame (
    val id : Int,
    val name : String,
    val slug : String,
    val image : String?,
    val rating : String?
)
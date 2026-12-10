package com.davidpoblete.gameapp.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TmbdGame (
    val id : Int,
    val name : String,
    val slug : String,
    @SerialName("background_image")
    val backgroundImage: String? = null,
    val rating : String?
)
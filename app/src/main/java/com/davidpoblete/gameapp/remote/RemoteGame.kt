package com.davidpoblete.gameapp.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RemoteGame (
    val id : Long,
    val name : String,
    val released: String,
    val slug : String,
    @SerialName("background_image")
    val backgroundImage: String? = null,
    val rating : String?
)
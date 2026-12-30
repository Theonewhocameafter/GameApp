package com.davidpoblete.gameapp.ui.screens.detail

import com.davidpoblete.gameapp.model.Game

data class DetailState(
    val isLoading: Boolean = false,
    val errorMessage: Int? = null,
    val ready: Game? = null
)
package com.davidpoblete.gameapp.ui.screens.home

import com.davidpoblete.gameapp.model.Game

data class HomeUiState (
    val isLoading: Boolean = false,
    val errorMessage: Int? = null,
    val ready: List<Game> = emptyList()
)
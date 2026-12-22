package com.davidpoblete.gameapp.ui.screens.home

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.davidpoblete.gameapp.R
import com.davidpoblete.gameapp.repository.GamesRepository
import kotlinx.coroutines.launch
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException

class HomeViewModel internal constructor(
    private val gamesRepository: GamesRepository
) : ViewModel() {

    constructor() : this(GamesRepository())

    var state by mutableStateOf(HomeUiState())
        private set

    init {
        loadGames()
    }

    fun retry() = loadGames()

    private fun loadGames() {
        if (state.isLoading) return

        state = HomeUiState(isLoading = true)

        viewModelScope.launch {
            state = try {
                HomeUiState(
                    ready = gamesRepository.fetchGames()
                )
            } catch (error: HttpException) {
                Log.e("GameAppDebug", "Error HTTP ${error.code()}: ${error.message()}", error)
                val message = when (error.code()) {
                    401, 403 -> R.string.movies_auth_error
                    else -> R.string.movies_server_error
                }
                HomeUiState(errorMessage = message)
            } catch (error: IOException) {
                Log.e("GameAppDebug", "Error de red / IO", error)
                HomeUiState(errorMessage = R.string.movies_connection_error)
            } catch (error: SerializationException) {
                Log.e("GameAppDebug", "Error al parsear JSON", error)
                HomeUiState(errorMessage = R.string.movies_response_error)
            }
        }
    }
}

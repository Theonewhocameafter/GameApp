package com.davidpoblete.gameapp.ui.screens.home

import android.net.http.HttpException
import android.os.Build
import androidx.annotation.RequiresExtension
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.davidpoblete.gameapp.R
import com.davidpoblete.gameapp.repository.GamesRepository
import kotlinx.coroutines.launch
import kotlinx.serialization.SerializationException
import okio.IOException

@RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
class HomeViewModel internal constructor(
    private val gamesRepository: GamesRepository
) : ViewModel() {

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
            } catch (error: retrofit2.HttpException) {
                val message = when (error.code()) {
                    401, 403 -> R.string.movies_auth_error
                    else -> R.string.movies_server_error
                }
                HomeUiState(errorMessage = message)

            } catch (_: java.io.IOException) {
                HomeUiState(errorMessage = R.string.movies_connection_error)
            } catch (_: SerializationException) {
                HomeUiState(errorMessage = R.string.movies_response_error)
            }
        }
    }

}
package com.davidpoblete.gameapp.ui.screens.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.davidpoblete.gameapp.R
import com.davidpoblete.gameapp.repository.GamesRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

internal class DetailViewModel(val gameId: Long) : ViewModel() {

    var state by mutableStateOf(DetailState(isLoading = true))
        private set

    private val gamesRepository = GamesRepository()

    init {
        loadDetail()
    }

    fun loadDetail() {
        state = DetailState(isLoading = true)

        viewModelScope.launch {
            state = try {
                DetailState(
                    ready = gamesRepository.fetchGameDetail(gameId)
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                DetailState(
                    errorMessage = R.string.error_loading_game
                )
            }
        }
    }
}
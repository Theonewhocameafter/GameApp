package com.davidpoblete.gameapp.ui.screens.home

import android.os.Build
import androidx.annotation.RequiresExtension
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.davidpoblete.gameapp.R
import com.davidpoblete.gameapp.model.Game
import com.davidpoblete.gameapp.ui.component.GameItem

@RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel(),
    onGameClick: (Game) -> Unit
) {
    HomeContent(
        state = viewModel.state,
        onRetry = viewModel::retry,
        onGameClick = onGameClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun HomeContent(
    state: HomeUiState,
    onRetry: () -> Unit,
    onGameClick: (Game) -> Unit
) {

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "GAMES APP",

                        style = TextStyle(
                            fontSize = 30.sp,
                            fontStyle = FontStyle.Normal,
                            fontFamily = FontFamily.SansSerif
                        )
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Gray,
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(color = Color.DarkGray),
            contentAlignment = Alignment.Center
        ) {
            when {

                state.isLoading -> CircularProgressIndicator()

                state.errorMessage != null -> Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(stringResource(state.errorMessage))
                    Button(onClick = onRetry) {
                        Text(stringResource(R.string.retry))
                    }
                }

                else -> LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    // lista de GameItem
                    items(state.ready) { game ->
                        GameItem(
                            game = game
                        ) {
                            onGameClick(game)
                        }

                    }
                }

            }

        }

    }

}

@Preview
@Composable
fun HomeScreenPreview() {
    HomeContent(
        state = HomeUiState(
            ready = emptyList(),
            isLoading = false
        ),
        onRetry = {},
        onGameClick = {}
    )
}
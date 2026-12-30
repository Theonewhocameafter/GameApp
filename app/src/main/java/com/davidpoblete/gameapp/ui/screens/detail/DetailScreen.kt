package com.davidpoblete.gameapp.ui.screens.detail

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun DetailScreen(
    vm: DetailViewModel,
    onBack: () -> Unit
) {

    val state = vm.state

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(state.ready?.name ?: "Game details")
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Back")
                    }
                }
            )
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {

            when {
                state.isLoading -> {
                    CircularProgressIndicator()
                }

                state.errorMessage != null -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(stringResource(state.errorMessage))

                        Button(onClick = { vm.loadDetail() }) {
                            Text("Retry")
                        }
                    }
                }

                state.ready != null -> {
                    //TODO()
                    Text(state.ready.name)
                }
            }
        }
    }
}
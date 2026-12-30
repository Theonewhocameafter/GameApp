package com.davidpoblete.gameapp

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.davidpoblete.gameapp.ui.screens.detail.DetailScreen
import com.davidpoblete.gameapp.ui.screens.detail.DetailViewModel

class DetailActivity : ComponentActivity() {

    @SuppressLint("ViewModelConstructorInComposable")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val gameId = intent.getLongExtra("id", -1)

        enableEdgeToEdge()
        setContent {
            DetailScreen(
                vm = DetailViewModel(gameId = gameId),
                onBack = {
                    finish()
                }
            )
        }

    }
}
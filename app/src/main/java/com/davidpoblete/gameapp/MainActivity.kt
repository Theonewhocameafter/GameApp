package com.davidpoblete.gameapp

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresExtension
import androidx.compose.material3.Surface
import com.davidpoblete.gameapp.model.Game
import com.davidpoblete.gameapp.ui.screens.home.HomeScreen


class MainActivity : ComponentActivity() {
    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Surface {
                HomeScreen(
                    onGameClick = { game ->
                        navigateToDetailScreen(game)
                    }
                )
            }
        }
    }

    private fun navigateToDetailScreen(game: Game){

        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("id", game.id)
        startActivity(intent)

    }
}



package com.coder.comicsapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.rememberScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.coder.comicsapplication.ui.theme.ComicsApplicationTheme
import com.coder.comicsapplication.view.CharacterDetailScreen
import com.coder.comicsapplication.view.CharactersBottomNav
import com.coder.comicsapplication.view.CollectionScreen
import com.coder.comicsapplication.view.LibraryScreen
import com.coder.comicsapplication.viewmodel.LibraryApiViewModel
import dagger.hilt.android.AndroidEntryPoint

sealed class Destination(val route: String) {
    object Library : Destination("library")
    object Collection : Destination("collection")
    object CharacterDetail : Destination("character/{characterId}") {
        fun createRoute(characterId: Int?) = "character/$characterId"
    }
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val lvm by viewModels<LibraryApiViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComicsApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colors.background
                ) {
                    val navController = rememberNavController()
                    characterScaffold(navController = navController, viewModel = lvm)
                }
            }
        }
    }
}

@Composable
fun characterScaffold(navController: NavHostController, viewModel: LibraryApiViewModel) {
    val scaffoldState = rememberScaffoldState()

    androidx.compose.material.Scaffold(
        scaffoldState = scaffoldState,
        bottomBar = { CharactersBottomNav(navController) }) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Destination.Library.route
        ) {
            composable(Destination.Library.route) {
                LibraryScreen(navController, viewModel, paddingValues)
            }

            composable(Destination.Collection.route) {
                CollectionScreen()
            }

            composable((Destination.CharacterDetail.route)) {
                CharacterDetailScreen()
            }
        }
    }
}


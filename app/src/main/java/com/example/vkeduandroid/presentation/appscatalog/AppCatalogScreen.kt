package com.example.vkeduandroid.presentation.appscatalog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.vkeduandroid.R
import kotlinx.coroutines.flow.Flow

@Composable
fun AppCatalogScreen(navController: NavController) {

    val viewModel = hiltViewModel<AppCatalogViewModel>()
    val state by viewModel.state.collectAsState()
    val events = viewModel.events

    val snackbarHostState = remember { SnackbarHostState() }

    ObserveEvents(
        events = events,
        snackbarHostState = snackbarHostState,
        navController
    )
    Scaffold(
        snackbarHost = {
            SnackbarHost(snackbarHostState)
        },
        modifier = Modifier.background(MaterialTheme.colorScheme.surface)
    ) { contentPadding ->
        when (val currentState = state) {
            is AppCatalogState.Loading -> {
                AppCatalogLoading(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                        .padding(contentPadding),
                )
            }

            is AppCatalogState.Error -> {
                AppCatalogError(
                    onRefreshClick = { viewModel.getAppList() },
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                        .padding(contentPadding),
                )
            }

            is AppCatalogState.Content -> {
                AppCatalogContent(
                    content = currentState,
                    onLogoClick = {
                        viewModel.showUnderDevelopmentMessage()
                    },
                    onAppCardClick = { id ->
                        viewModel.navigateToDetails(id)
                    },
                )
            }
        }
    }
}

@Composable
private fun ObserveEvents(
    events: Flow<AppCatalogEvent>,
    snackbarHostState: SnackbarHostState,
    navController: NavController
) {
    val underDevelopementText = stringResource(R.string.under_development)

    LaunchedEffect(Unit) {
        events.collect { event ->
            when (event) {
                is AppCatalogEvent.UnderDevelopment -> {
                    snackbarHostState.showSnackbar(underDevelopementText)
                }
                is AppCatalogEvent.NavigateToAppDetails -> {
                    navController.navigate("details/${event.id}")
                }
            }
        }
    }
}
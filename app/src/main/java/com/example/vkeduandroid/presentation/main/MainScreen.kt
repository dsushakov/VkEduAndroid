package com.example.vkeduandroid.presentation.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import kotlinx.coroutines.launch

@Composable
fun MainScreen(
    viewModel: MainViewModel = hiltViewModel()
) {
    val context = LocalContext.current

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            TextField(
                value = viewModel.userInput,
                onValueChange = { viewModel.updateMessage(it) },
            )
            Button(
                enabled = viewModel.userInput.isNotEmpty(),
                onClick = { viewModel.navigateToSecondActivity(context) }
            ) {
                Text("Открыть вторую Activity")
            }
            Button(
                enabled = viewModel.userInput.isNotEmpty(),
                onClick = {
                    val result = viewModel.handlePhoneAction(context)
                    if (!result) {
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                "Неверный формат номера телефона",
                                withDismissAction = true,
                                duration = SnackbarDuration.Short)
                        }
                    }
                }) {
                Text("Позвонить другу")
            }
            Button(
                enabled = viewModel.userInput.isNotEmpty(),
                onClick = { viewModel.shareText(context) }) {
                Text("Поделиться текстом")
            }
        }

    }
}
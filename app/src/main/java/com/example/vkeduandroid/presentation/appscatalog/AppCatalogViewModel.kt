package com.example.vkeduandroid.presentation.appscatalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vkeduandroid.domain.appcatalog.GetCatalogAppUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.Channel.Factory.BUFFERED
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppCatalogViewModel @Inject constructor(
    private val getCatalogAppUseCase: GetCatalogAppUseCase
) : ViewModel() {
    private val _state = MutableStateFlow<AppCatalogState>(AppCatalogState.Loading)
    val state = _state.asStateFlow()

    private val _events = Channel<AppCatalogEvent>(BUFFERED)
    val events = _events.receiveAsFlow()

    init {
        getAppList()
    }

    fun showUnderDevelopmentMessage() {
        viewModelScope.launch {
            _events.send(AppCatalogEvent.UnderDevelopment)
        }
    }

    fun navigateToDetails(id: String) {
        viewModelScope.launch {
            _events.send(AppCatalogEvent.NavigateToAppDetails(id))
        }
    }

    fun getAppList() {
        viewModelScope.launch {
            _state.value = AppCatalogState.Loading

            runCatching {
                val apps = getCatalogAppUseCase()

                _state.value = AppCatalogState.Content(
                    apps = apps
                )
            }.onFailure {
                _state.value = AppCatalogState.Error
            }
        }
    }
}
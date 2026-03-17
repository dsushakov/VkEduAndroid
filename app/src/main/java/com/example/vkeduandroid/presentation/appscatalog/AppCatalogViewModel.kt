package com.example.vkeduandroid.presentation.appscatalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vkeduandroid.data.CatalogApp
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.Channel.Factory.BUFFERED
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class AppCatalogViewModel: ViewModel() {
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

    fun navigateToDetails() {
        viewModelScope.launch {
            _events.send(AppCatalogEvent.NavigateToAppDetails)
        }
    }

    fun getAppList() {
        viewModelScope.launch {
            _state.value = AppCatalogState.Loading

            runCatching {
                // Эмулируем загрузку с бэкенда
                delay(2.seconds)

                // В будущем заменим этот метод на вызов API.
                val app = CatalogApp(
                    name = "Гильдия Героев: Экшен ММО РПГ",
                    category = com.example.vkeduandroid.data.Category.GAME,
                    iconUrl = "https://static.rustore.ru/imgproxy/APsbtHxkVa4MZ0DXjnIkSwFQ_KVIcqHK9o3gHY6pvOQ/preset:web_app_icon_62/plain/https://static.rustore.ru/apk/393868735/content/ICON/3f605e3e-f5b3-434c-af4d-77bc5f38820e.png@webp",
                    description = "Легендарный рейд героев в Фэнтези РПГ. Станьте героем гильдии и зразите мастера подземелья!"
                )


                _state.value = AppCatalogState.Content(
                    apps = List(10) { app }
                )
            }.onFailure {
                _state.value = AppCatalogState.Error
            }
        }
    }
}
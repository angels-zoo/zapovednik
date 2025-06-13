package ru.sangel.zaya.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import ru.sangel.zaya.data.settings.AppPrefs

class MainViewModel(
    private val appPrefs: AppPrefs
) : ViewModel() {
    fun updateLocation(
        latitude: Double,
        longtude: Double,
    ) {
        viewModelScope.launch {
            if (appPrefs.isAuthorized()) {
                // TODO: обновлять местополежение (даже не в опасности) когда появится такое API
            }
        }
    }
}

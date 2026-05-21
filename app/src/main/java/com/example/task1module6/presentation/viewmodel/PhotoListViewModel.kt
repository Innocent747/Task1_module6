package com.example.task1module6.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.task1module6.domain.model.Photo
import com.example.task1module6.domain.usecase.GetPhotosUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class PhotoListUiState {
    object Loading : PhotoListUiState()
    data class Success(val photos: List<Photo>) : PhotoListUiState()
    data class Error(val message: String) : PhotoListUiState()
}

@HiltViewModel
class PhotoListViewModel @Inject constructor(
    private val getPhotosUseCase: GetPhotosUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<PhotoListUiState>(PhotoListUiState.Loading)
    val uiState: StateFlow<PhotoListUiState> = _uiState

    init {
        loadPhotos()
    }

    fun loadPhotos() {
        viewModelScope.launch {
            _uiState.value = PhotoListUiState.Loading
            try {
                val photos = getPhotosUseCase()
                _uiState.value = PhotoListUiState.Success(photos)
            } catch (e: Exception) {
                _uiState.value = PhotoListUiState.Error(e.message ?: "Неизвестная ошибка")
            }
        }
    }
}

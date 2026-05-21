package com.example.task1module6.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.task1module6.domain.model.Photo
import com.example.task1module6.domain.usecase.GetPhotosUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class PhotoDetailUiState {
    object Loading : PhotoDetailUiState()
    data class Success(val photo: Photo) : PhotoDetailUiState()
    data class Error(val message: String) : PhotoDetailUiState()
}

@HiltViewModel
class PhotoDetailViewModel @Inject constructor(
    private val getPhotosUseCase: GetPhotosUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val photoId: String = savedStateHandle["photoId"] ?: ""

    private val _uiState = MutableStateFlow<PhotoDetailUiState>(PhotoDetailUiState.Loading)
    val uiState: StateFlow<PhotoDetailUiState> = _uiState

    init {
        loadPhoto()
    }

    fun loadPhoto() {
        viewModelScope.launch {
            _uiState.value = PhotoDetailUiState.Loading
            try {
                val photos = getPhotosUseCase(limit = 100)
                val photo = photos.find { it.id == photoId }
                if (photo != null) {
                    _uiState.value = PhotoDetailUiState.Success(photo)
                } else {
                    _uiState.value = PhotoDetailUiState.Error("Фото не найдено")
                }
            } catch (e: Exception) {
                _uiState.value = PhotoDetailUiState.Error(e.message ?: "Неизвестная ошибка")
            }
        }
    }
}

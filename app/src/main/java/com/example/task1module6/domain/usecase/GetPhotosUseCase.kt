package com.example.task1module6.domain.usecase

import com.example.task1module6.domain.model.Photo
import com.example.task1module6.domain.repository.PhotoRepository
import javax.inject.Inject

class GetPhotosUseCase @Inject constructor(
    private val repository: PhotoRepository
) {
    suspend operator fun invoke(page: Int = 1, limit: Int = 30): List<Photo> {
        return repository.getPhotos(page, limit)
    }
}

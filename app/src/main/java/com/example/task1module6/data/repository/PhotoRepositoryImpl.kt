package com.example.task1module6.data.repository

import com.example.task1module6.data.remote.api.PicsumApi
import com.example.task1module6.domain.model.Photo
import com.example.task1module6.domain.repository.PhotoRepository
import javax.inject.Inject

class PhotoRepositoryImpl @Inject constructor(
    private val api: PicsumApi
) : PhotoRepository {

    override suspend fun getPhotos(page: Int, limit: Int): List<Photo> {
        return api.getPhotos(page, limit).map { dto ->
            Photo(
                id = dto.id,
                author = dto.author,
                width = dto.width,
                height = dto.height,
                url = dto.url,
                downloadUrl = dto.downloadUrl,
                thumbnailUrl = "https://picsum.photos/id/${dto.id}/400/300"
            )
        }
    }
}

package com.example.task1module6.presentation.navigation

sealed class Screen(val route: String) {
    object PhotoList : Screen("photo_list")
    object PhotoDetail : Screen("photo_detail/{photoId}") {
        fun createRoute(photoId: String) = "photo_detail/$photoId"
    }
}

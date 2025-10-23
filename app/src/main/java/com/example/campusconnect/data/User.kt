package com.example.campusconnect.data

import androidx.annotation.DrawableRes

data class User(
    val id: String,
    val name: String,
    val age: Int,
    val course: String,
    val bio: String,
    val interests: List<String>,
    @DrawableRes val profilePic: Int,
    val additionalPhotos: List<Int> = emptyList()
)

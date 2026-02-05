package com.coder.comicsapplication.model

data class CharactersApiResponse(
    val success: Boolean? = null,
    val totalPhotos: Int? = null,
    val message: String? = null,
    val offset: Int? = null,
    val limit: Int? = null,
    val photos: ArrayList<Photos> = arrayListOf()
)
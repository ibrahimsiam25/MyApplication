package com.example.myapplication.domain.entity

data class Article(
    val id: String,
    val name: String,
    val content: String,
    val publishedAt: String,
    val imageUrl: String,
    val isFavorite: Boolean = false,
)

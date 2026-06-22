package com.example.myapplication.domain.usecase

import com.example.myapplication.domain.repository.ArticleRepository

class ToggleFavoriteUseCase(
    private val repository: ArticleRepository,
) {
    suspend operator fun invoke(id: String) {
        repository.toggleFavorite(id)
    }
}

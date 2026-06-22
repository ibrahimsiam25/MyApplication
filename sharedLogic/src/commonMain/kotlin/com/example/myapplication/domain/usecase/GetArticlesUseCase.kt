package com.example.myapplication.domain.usecase

import com.example.myapplication.domain.entity.Article
import com.example.myapplication.domain.repository.ArticleRepository
import kotlinx.coroutines.flow.Flow

class GetArticlesUseCase(
    private val repository: ArticleRepository,
) {
    operator fun invoke(): Flow<List<Article>> {
        return repository.getArticles()
    }
}

package com.example.myapplication.domain.repository

import com.example.myapplication.domain.entity.Article
import kotlinx.coroutines.flow.Flow

interface ArticleRepository {
    fun getArticles(): Flow<List<Article>>
    suspend fun toggleFavorite(id: String)
}

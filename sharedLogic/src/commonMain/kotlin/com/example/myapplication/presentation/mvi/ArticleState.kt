package com.example.myapplication.presentation.mvi

import com.example.myapplication.domain.entity.Article

data class ArticleState(
    val articles: List<Article> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
)

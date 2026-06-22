package com.example.myapplication.presentation.mvi

sealed class ArticleIntent {
    data object GetArticles : ArticleIntent()
    data class ToggleFavorite(val id: String) : ArticleIntent()
}

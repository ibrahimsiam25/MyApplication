package com.example.myapplication.presentation.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.domain.usecase.GetArticlesUseCase
import com.example.myapplication.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ArticleViewModel(
    private val getArticlesUseCase: GetArticlesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(ArticleState())
    val state: StateFlow<ArticleState> = _state.asStateFlow()

    fun processIntent(intent: ArticleIntent) {
        when (intent) {
            is ArticleIntent.GetArticles -> getArticles()
            is ArticleIntent.ToggleFavorite -> toggleFavorite(intent.id)
        }
    }

    private fun getArticles() {
        viewModelScope.launch {
            getArticlesUseCase()
                .onStart {
                    _state.update { it.copy(isLoading = true, error = null) }
                }
                .catch { throwable ->
                    _state.update {
                        it.copy(isLoading = false, error = throwable.message)
                    }
                }
                .collect { articles ->
                    _state.update {
                        it.copy(articles = articles, isLoading = false, error = null)
                    }
                }
        }
    }

    private fun toggleFavorite(id: String) {
        viewModelScope.launch {
            try {
                toggleFavoriteUseCase(id)
            } catch (e: Exception) {
                _state.update { it.copy(error = e.message) }
            }
        }
    }
}

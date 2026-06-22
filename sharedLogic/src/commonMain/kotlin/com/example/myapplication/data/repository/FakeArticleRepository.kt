package com.example.myapplication.data.repository

import com.example.myapplication.domain.entity.Article
import com.example.myapplication.domain.repository.ArticleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FakeArticleRepository : ArticleRepository {

    private val _articles = MutableStateFlow(
        listOf(
            Article(
                id = "1",
                name = "Kotlin Multiplatform Goes Stable",
                content = "Kotlin Multiplatform has officially reached stable status, enabling developers to share business logic across Android, iOS, web, and desktop platforms with a single codebase.",
                publishedAt = "2026-06-20T10:30:00Z",
                imageUrl = "https://picsum.photos/seed/kotlin/800/400",
            ),
            Article(
                id = "2",
                name = "Jetpack Compose Best Practices",
                content = "Discover the latest best practices for building performant and maintainable UIs with Jetpack Compose, including state management patterns and recomposition optimization.",
                publishedAt = "2026-06-18T14:00:00Z",
                imageUrl = "https://picsum.photos/seed/compose/800/400",
            ),
            Article(
                id = "3",
                name = "Clean Architecture in Mobile Apps",
                content = "A deep dive into implementing Clean Architecture in mobile applications, covering the separation of concerns between domain, data, and presentation layers.",
                publishedAt = "2026-06-15T09:15:00Z",
                imageUrl = "https://picsum.photos/seed/architecture/800/400",
            ),
            Article(
                id = "4",
                name = "Coroutines and Flow: Advanced Patterns",
                content = "Explore advanced Kotlin coroutines and Flow patterns including SharedFlow, StateFlow, and structured concurrency for building reactive applications.",
                publishedAt = "2026-06-12T16:45:00Z",
                imageUrl = "https://picsum.photos/seed/coroutines/800/400",
            ),
            Article(
                id = "5",
                name = "Material Design 3 Components Guide",
                content = "An in-depth guide to the new Material Design 3 components, covering dynamic color theming, updated typography, and the latest design tokens.",
                publishedAt = "2026-06-10T11:00:00Z",
                imageUrl = "https://picsum.photos/seed/material/800/400",
            ),
        )
    )

    override fun getArticles(): Flow<List<Article>> {
        return _articles.asStateFlow()
    }

    override suspend fun toggleFavorite(id: String) {
        _articles.update { articles ->
            articles.map { article ->
                if (article.id == id) article.copy(isFavorite = !article.isFavorite)
                else article
            }
        }
    }
}

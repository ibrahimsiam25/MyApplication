package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.data.repository.FakeArticleRepository
import com.example.myapplication.domain.usecase.GetArticlesUseCase
import com.example.myapplication.domain.usecase.ToggleFavoriteUseCase
import com.example.myapplication.presentation.mvi.ArticleViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        val repository = FakeArticleRepository()
        val viewModel = ArticleViewModel(
            getArticlesUseCase = GetArticlesUseCase(repository),
            toggleFavoriteUseCase = ToggleFavoriteUseCase(repository),
        )

        setContent {
            App(viewModel)
        }
    }
}
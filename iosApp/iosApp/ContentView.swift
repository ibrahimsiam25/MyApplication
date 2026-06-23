import SwiftUI
import SharedLogic

struct ContentView: View {
    @StateObject private var wrapper = ArticleViewModelWrapper()

    var body: some View {
        NavigationView {
            List(wrapper.articles, id: \.id) { article in
                VStack(alignment: .leading, spacing: 8) {
                    AsyncImage(url: URL(string: article.imageUrl)) { image in
                        image
                            .resizable()
                            .aspectRatio(contentMode: .fill)
                    } placeholder: {
                        Rectangle()
                            .fill(Color.gray.opacity(0.3))
                    }
                    .frame(height: 200)
                    .clipped()
                    .cornerRadius(8)

                    Text(article.name)
                        .font(.headline)

                    Text(article.content)
                        .font(.subheadline)
                        .foregroundColor(.secondary)
                        .lineLimit(2)

                    HStack {
                        Button(action: { wrapper.toggleFavorite(id: article.id) }) {
                            Image(systemName: article.isFavorite ? "heart.fill" : "heart")
                                .foregroundColor(article.isFavorite ? .red : .gray)
                        }
                        Spacer()
                        Text(String(article.publishedAt.prefix(10)))
                            .font(.caption)
                            .foregroundColor(.gray)
                    }
                }
                .padding(.vertical, 4)
            }
            .listStyle(.plain)
            .navigationTitle("Articles")
            .onAppear { wrapper.loadArticles() }
        }
    }
}

class ArticleViewModelWrapper: ObservableObject {
    private let repository = FakeArticleRepository()
    private let viewModel: ArticleViewModel

    @Published var articles: [Article] = []

    init() {
        let getUseCase = GetArticlesUseCase(repository: repository)
        let toggleUseCase = ToggleFavoriteUseCase(repository: repository)
        viewModel = ArticleViewModel(
            getArticlesUseCase: getUseCase,
            toggleFavoriteUseCase: toggleUseCase
        )
    }

    func loadArticles() {
        viewModel.processIntent(intent: ArticleIntent.GetArticles())
        FlowExtensionsKt.observe(viewModel.state) { state in
            if let state = state as? ArticleState {
                self.articles = state.articles
            }
        }
    }

    func toggleFavorite(id: String) {
        viewModel.processIntent(intent: ArticleIntent.ToggleFavorite(id: id))
    }
}
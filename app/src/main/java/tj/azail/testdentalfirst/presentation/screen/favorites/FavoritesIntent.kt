package tj.azail.testdentalfirst.presentation.screen.favorites

import tj.azail.testdentalfirst.domain.model.Product

sealed class FavoritesIntent {
    data class RemoveFromFavorites(val productId: Int) : FavoritesIntent()
    data class AddToCart(val product: Product) : FavoritesIntent()
    data object BackClicked : FavoritesIntent()
}

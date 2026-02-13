package tj.azail.testdentalfirst.presentation.screen.catalog

import tj.azail.testdentalfirst.domain.model.Product

sealed class CatalogIntent {
    data class AddToCart(val product: Product) : CatalogIntent()
    data class IncreaseQuantity(val productId: Int) : CatalogIntent()
    data class DecreaseQuantity(val productId: Int) : CatalogIntent()
    data class ToggleFavorite(val product: Product) : CatalogIntent()
    data object NavigateToCart : CatalogIntent()
    data object NavigateToFavorites : CatalogIntent()
}

package tj.azail.testdentalfirst.presentation.screen.cart

import tj.azail.testdentalfirst.domain.model.Product

sealed class CartIntent {
    data class IncreaseQuantity(val productId: Int) : CartIntent()
    data class DecreaseQuantity(val productId: Int) : CartIntent()
    data class RemoveItem(val productId: Int) : CartIntent()
    data class ToggleFavorite(val product: Product) : CartIntent()
    data object PlaceOrder : CartIntent()
    data object BackClicked : CartIntent()
}

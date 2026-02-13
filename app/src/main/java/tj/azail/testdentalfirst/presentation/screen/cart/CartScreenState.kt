package tj.azail.testdentalfirst.presentation.screen.cart

import tj.azail.testdentalfirst.domain.model.CartItem

data class CartScreenState(
    val items: List<CartItem> = emptyList(),
    val totalPrice: Int = 0,
    val favoriteIds: Set<Int> = emptySet()
)

package tj.azail.testdentalfirst.presentation.screen.favorites

import tj.azail.testdentalfirst.domain.model.Product

data class FavoritesScreenState(
    val favorites: List<Product> = emptyList(),
    val cartQuantities: Map<Int, Int> = emptyMap()
)

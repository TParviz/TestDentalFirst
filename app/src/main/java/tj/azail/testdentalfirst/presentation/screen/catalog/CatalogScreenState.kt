package tj.azail.testdentalfirst.presentation.screen.catalog

import tj.azail.testdentalfirst.domain.model.Product

data class CatalogScreenState(
    val products: List<Product> = emptyList(),
    val cartItemCount: Int = 0,
    val cartQuantities: Map<Int, Int> = emptyMap(),
    val favoriteIds: Set<Int> = emptySet(),
    val isLoading: Boolean = false,
    val error: String? = null
)

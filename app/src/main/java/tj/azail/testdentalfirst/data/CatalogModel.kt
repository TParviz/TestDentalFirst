package tj.azail.testdentalfirst.data

import tj.azail.testdentalfirst.domain.model.CatalogCategory

data class CatalogResponse(
    val catalog: List<CatalogCategory>,
    val products: List<FlatProduct>?
)

data class FlatProduct(
    val id: Int,
    val name: String,
    val image: String,
    val price: Int,
    val description: String,
    val oldPrice: Int? = null,
    val discount: Int? = null,
    val rating: Double? = null,
    val reviewCount: Int? = null,
    val isNew: Boolean = false,
    val isSale: Boolean = false
)
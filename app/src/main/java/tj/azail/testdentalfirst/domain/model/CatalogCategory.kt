package tj.azail.testdentalfirst.domain.model

data class CatalogCategory(
    val id: Int,
    val name: String,
    val image: String,
    val description: String,
    val items: List<CatalogCategory>? = null,
    val price: Int? = null,
    val oldPrice: Int? = null,
    val discount: Int? = null,
    val rating: Double? = null,
    val reviewCount: Int? = null,
    val isNew: Boolean = false,
    val isSale: Boolean = false
)

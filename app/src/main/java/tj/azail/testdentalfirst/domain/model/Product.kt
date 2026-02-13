package tj.azail.testdentalfirst.domain.model

data class Product(
    val id: Int,
    val name: String,
    val image: String,
    val price: Int,
    val description: String,
    val discount: Int? = null,
    val rating: Double? = null,
    val reviewCount: Int? = null,
    val isNew: Boolean = false
)
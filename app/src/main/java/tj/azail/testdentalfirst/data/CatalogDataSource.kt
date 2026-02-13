package tj.azail.testdentalfirst.data

import tj.azail.testdentalfirst.data.api.CatalogApiService
import tj.azail.testdentalfirst.domain.model.CatalogCategory
import tj.azail.testdentalfirst.domain.model.Product
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CatalogDataSource @Inject constructor(
    private val apiService: CatalogApiService
) {

    suspend fun getProducts(): List<Product> {
        val url = "https://drive.google.com/uc?export=download&id=1bIgYsUcdnXbPVD-euR5juTck8HHkrZvM"
        val root = apiService.getCatalog(url)

        val products = mutableListOf<Product>()
        root.catalog.forEach { extractProducts(it, products) }
        root.products?.forEach { fp ->
            products.add(
                Product(
                    id = fp.id,
                    name = fp.name,
                    image = fp.image,
                    price = fp.price,
                    description = fp.description,
                    discount = fp.discount,
                    rating = fp.rating,
                    reviewCount = fp.reviewCount,
                    isNew = fp.isNew,
                )
            )
        }
        return products
    }

    private fun extractProducts(category: CatalogCategory, result: MutableList<Product>) {
        if (category.price != null) {
            result.add(
                Product(
                    id = category.id,
                    name = category.name,
                    image = category.image,
                    price = category.price,
                    description = category.description,
                    discount = category.discount,
                    rating = category.rating,
                    reviewCount = category.reviewCount,
                    isNew = category.isNew,
                )
            )
        }
        category.items?.forEach { extractProducts(it, result) }
    }
}
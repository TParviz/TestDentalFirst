package tj.azail.testdentalfirst.data.repository

import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import tj.azail.testdentalfirst.domain.model.Product
import javax.inject.Inject
import javax.inject.Singleton
import androidx.core.content.edit

@Singleton
class FavoritesRepository @Inject constructor(
    private val prefs: SharedPreferences,
    private val gson: Gson
) {

    private val _favorites = MutableStateFlow(loadFavorites())
    val favorites: StateFlow<List<Product>> = _favorites.asStateFlow()

    fun toggleFavorite(product: Product) {
        _favorites.update { items ->
            if (items.any { it.id == product.id }) {
                items.filter { it.id != product.id }
            } else {
                items + product
            }
        }
        saveFavorites()
    }

    fun isFavorite(productId: Int): Boolean {
        return _favorites.value.any { it.id == productId }
    }

    fun removeFromFavorites(productId: Int) {
        _favorites.update { items ->
            items.filter { it.id != productId }
        }
        saveFavorites()
    }

    private fun saveFavorites() {
        val json = gson.toJson(_favorites.value)
        prefs.edit { putString(KEY_FAVORITES, json) }
    }

    private fun loadFavorites(): List<Product> {
        val json = prefs.getString(KEY_FAVORITES, null) ?: return emptyList()
        val type = object : TypeToken<List<Product>>() {}.type
        return gson.fromJson(json, type)
    }

    companion object {
        private const val KEY_FAVORITES = "favorite_items"
    }
}

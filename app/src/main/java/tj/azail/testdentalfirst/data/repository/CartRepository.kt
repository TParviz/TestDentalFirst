package tj.azail.testdentalfirst.data.repository

import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import tj.azail.testdentalfirst.domain.model.CartItem
import tj.azail.testdentalfirst.domain.model.Product
import javax.inject.Inject
import javax.inject.Singleton
import androidx.core.content.edit

@Singleton
class CartRepository @Inject constructor(
    private val prefs: SharedPreferences,
    private val gson: Gson
) {

    private val _cartItems = MutableStateFlow(loadCart())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    fun addToCart(product: Product) {
        _cartItems.update { items ->
            val existing = items.find { it.product.id == product.id }
            if (existing != null) {
                items.map {
                    if (it.product.id == product.id) it.copy(quantity = it.quantity + 1) else it
                }
            } else {
                items + CartItem(product = product, quantity = 1)
            }
        }
        saveCart()
    }

    fun increaseQuantity(productId: Int) {
        _cartItems.update { items ->
            items.map {
                if (it.product.id == productId) it.copy(quantity = it.quantity + 1) else it
            }
        }
        saveCart()
    }

    fun decreaseQuantity(productId: Int) {
        _cartItems.update { items ->
            items.mapNotNull {
                if (it.product.id == productId) {
                    if (it.quantity > 1) it.copy(quantity = it.quantity - 1) else null
                } else it
            }
        }
        saveCart()
    }

    fun removeItem(productId: Int) {
        _cartItems.update { items ->
            items.filter { it.product.id != productId }
        }
        saveCart()
    }

    fun clearCart() {
        _cartItems.update { emptyList() }
        saveCart()
    }

    private fun saveCart() {
        val json = gson.toJson(_cartItems.value)
        prefs.edit { putString(KEY_CART, json) }
    }

    private fun loadCart(): List<CartItem> {
        val json = prefs.getString(KEY_CART, null) ?: return emptyList()
        val type = object : TypeToken<List<CartItem>>() {}.type
        return gson.fromJson(json, type)
    }

    companion object {
        private const val KEY_CART = "cart_items"
    }
}
package tj.azail.testdentalfirst.presentation.screen.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import tj.azail.testdentalfirst.core.navigation.AppNavigator
import tj.azail.testdentalfirst.core.ui.IntentHandler
import tj.azail.testdentalfirst.data.repository.CartRepository
import tj.azail.testdentalfirst.data.repository.FavoritesRepository
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartRepository: CartRepository,
    private val favoritesRepository: FavoritesRepository,
    private val navigator: AppNavigator
) : ViewModel(), IntentHandler<CartIntent> {

    val state: StateFlow<CartScreenState> = combine(
        cartRepository.cartItems,
        favoritesRepository.favorites
    ) { items, favorites ->
        CartScreenState(
            items = items,
            totalPrice = items.sumOf { it.product.price * it.quantity },
            favoriteIds = favorites.map { it.id }.toSet()
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), CartScreenState())

    override fun handleIntent(intent: CartIntent) {
        when (intent) {
            is CartIntent.IncreaseQuantity -> cartRepository.increaseQuantity(intent.productId)
            is CartIntent.DecreaseQuantity -> cartRepository.decreaseQuantity(intent.productId)
            is CartIntent.RemoveItem -> cartRepository.removeItem(intent.productId)
            is CartIntent.ToggleFavorite -> favoritesRepository.toggleFavorite(intent.product)
            is CartIntent.PlaceOrder -> {
                cartRepository.clearCart()
            }
            is CartIntent.BackClicked -> {
                viewModelScope.launch {
                    navigator.navigateBack()
                }
            }
        }
    }
}

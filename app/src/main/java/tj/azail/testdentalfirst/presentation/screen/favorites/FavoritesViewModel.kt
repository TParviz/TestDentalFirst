package tj.azail.testdentalfirst.presentation.screen.favorites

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
class FavoritesViewModel @Inject constructor(
    private val favoritesRepository: FavoritesRepository,
    private val cartRepository: CartRepository,
    private val navigator: AppNavigator
) : ViewModel(), IntentHandler<FavoritesIntent> {

    val state: StateFlow<FavoritesScreenState> = combine(
        favoritesRepository.favorites,
        cartRepository.cartItems
    ) { favorites, cartItems ->
        FavoritesScreenState(
            favorites = favorites,
            cartQuantities = cartItems.associate { it.product.id to it.quantity }
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        FavoritesScreenState()
    )

    override fun handleIntent(intent: FavoritesIntent) {
        when (intent) {
            is FavoritesIntent.RemoveFromFavorites -> {
                favoritesRepository.removeFromFavorites(intent.productId)
            }
            is FavoritesIntent.AddToCart -> {
                cartRepository.addToCart(intent.product)
            }
            is FavoritesIntent.BackClicked -> {
                viewModelScope.launch {
                    navigator.navigateBack()
                }
            }
        }
    }
}

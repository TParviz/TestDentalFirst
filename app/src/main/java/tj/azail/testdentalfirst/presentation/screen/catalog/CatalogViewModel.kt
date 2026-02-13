package tj.azail.testdentalfirst.presentation.screen.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.launch
import tj.azail.testdentalfirst.core.navigation.AppNavigator
import tj.azail.testdentalfirst.core.ui.IntentHandler
import tj.azail.testdentalfirst.data.repository.CartRepository
import tj.azail.testdentalfirst.data.repository.FavoritesRepository
import tj.azail.testdentalfirst.data.CatalogDataSource
import tj.azail.testdentalfirst.domain.model.Product
import tj.azail.testdentalfirst.presentation.navigation.Routes
import javax.inject.Inject

@HiltViewModel
class CatalogViewModel @Inject constructor(
    private val catalogDataSource: CatalogDataSource,
    private val cartRepository: CartRepository,
    private val favoritesRepository: FavoritesRepository,
    private val navigator: AppNavigator
) : ViewModel(), IntentHandler<CatalogIntent> {

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    private val _isLoading = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)

    val state: StateFlow<CatalogScreenState> = combine(
        _products,
        _isLoading,
        _error,
        cartRepository.cartItems,
        favoritesRepository.favorites
    ) { products, isLoading, error, cartItems, favorites ->
        CatalogScreenState(
            products = products,
            cartItemCount = cartItems.sumOf { it.quantity },
            cartQuantities = cartItems.associate { it.product.id to it.quantity },
            favoriteIds = favorites.map { it.id }.toSet(),
            isLoading = isLoading,
            error = error
        )
    }.stateIn(
        viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CatalogScreenState(isLoading = true)
    )

    init {
        loadProducts()
    }

    private fun loadProducts() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                _products.value = catalogDataSource.getProducts()
            } catch (e: Exception) {
                _error.value = e.message ?: "Ошибка загрузки каталога"
            } finally {
                _isLoading.value = false
            }
        }
    }

    override fun handleIntent(intent: CatalogIntent) {
        when (intent) {
            is CatalogIntent.AddToCart -> {
                cartRepository.addToCart(intent.product)
            }
            is CatalogIntent.IncreaseQuantity -> {
                cartRepository.increaseQuantity(intent.productId)
            }
            is CatalogIntent.DecreaseQuantity -> {
                cartRepository.decreaseQuantity(intent.productId)
            }
            is CatalogIntent.ToggleFavorite -> {
                favoritesRepository.toggleFavorite(intent.product)
            }
            is CatalogIntent.NavigateToCart -> {
                viewModelScope.launch {
                    navigator.navigateTo(Routes.CART)
                }
            }
            is CatalogIntent.NavigateToFavorites -> {
                viewModelScope.launch {
                    navigator.navigateTo(Routes.FAVORITES)
                }
            }
        }
    }
}

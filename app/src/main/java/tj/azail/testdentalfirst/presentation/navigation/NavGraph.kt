package tj.azail.testdentalfirst.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import tj.azail.testdentalfirst.presentation.screen.cart.CartScreen
import tj.azail.testdentalfirst.presentation.screen.catalog.CatalogScreen
import tj.azail.testdentalfirst.presentation.screen.favorites.FavoritesScreen

object Routes {
    const val CATALOG = "catalog"
    const val CART = "cart"
    const val FAVORITES = "favorites"
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.CATALOG
    ) {
        composable(Routes.CATALOG) {
            CatalogScreen()
        }
        composable(Routes.CART) {
            CartScreen()
        }
        composable(Routes.FAVORITES) {
            FavoritesScreen()
        }
    }
}

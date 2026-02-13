package tj.azail.testdentalfirst.core.navigation

import kotlinx.coroutines.channels.Channel

interface AppNavigator {
    val navigationChannel: Channel<NavigationIntent>
    suspend fun navigateBack()
    suspend fun navigateTo(route: String)
}

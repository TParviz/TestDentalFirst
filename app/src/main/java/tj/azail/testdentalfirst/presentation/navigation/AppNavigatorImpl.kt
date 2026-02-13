package tj.azail.testdentalfirst.presentation.navigation

import kotlinx.coroutines.channels.Channel
import tj.azail.testdentalfirst.core.navigation.AppNavigator
import tj.azail.testdentalfirst.core.navigation.NavigationIntent
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppNavigatorImpl @Inject constructor() : AppNavigator {

    override val navigationChannel: Channel<NavigationIntent> = Channel(Channel.BUFFERED)

    override suspend fun navigateBack() {
        navigationChannel.send(NavigationIntent.NavigateBack)
    }

    override suspend fun navigateTo(route: String) {
        navigationChannel.send(NavigationIntent.NavigateTo(route))
    }
}

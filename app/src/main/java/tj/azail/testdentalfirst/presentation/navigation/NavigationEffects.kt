package tj.azail.testdentalfirst.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import kotlinx.coroutines.flow.receiveAsFlow
import tj.azail.testdentalfirst.core.navigation.AppNavigator
import tj.azail.testdentalfirst.core.navigation.NavigationIntent

@Composable
fun NavigationEffects(
    navController: NavHostController,
    navigator: AppNavigator
) {
    LaunchedEffect(navigator) {
        navigator.navigationChannel.receiveAsFlow().collect { intent ->
            when (intent) {
                is NavigationIntent.NavigateBack -> {
                    navController.popBackStack()
                }
                is NavigationIntent.NavigateTo -> {
                    navController.navigate(intent.route)
                }
            }
        }
    }
}

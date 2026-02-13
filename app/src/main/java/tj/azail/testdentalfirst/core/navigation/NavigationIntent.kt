package tj.azail.testdentalfirst.core.navigation

sealed class NavigationIntent {
    data object NavigateBack : NavigationIntent()
    data class NavigateTo(val route: String) : NavigationIntent()
}

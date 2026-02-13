package tj.azail.testdentalfirst

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import tj.azail.testdentalfirst.core.navigation.AppNavigator
import tj.azail.testdentalfirst.presentation.navigation.NavGraph
import tj.azail.testdentalfirst.presentation.navigation.NavigationEffects
import tj.azail.testdentalfirst.ui.theme.TestDentalFirstTheme
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var navigator: AppNavigator

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestDentalFirstTheme {
                val navController = rememberNavController()
                NavigationEffects(navController = navController, navigator = navigator)
                NavGraph(navController = navController)
            }
        }
    }
}

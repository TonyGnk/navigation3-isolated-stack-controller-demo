package gr.tonygnk.navigation3stackcontroller

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import dagger.hilt.android.AndroidEntryPoint
import gr.tonygnk.navigation3stackcontroller.featurea.FeatureAKey
import gr.tonygnk.navigation3stackcontroller.featurea.FeatureAScreen
import gr.tonygnk.navigation3stackcontroller.featureb.FeatureBKey
import gr.tonygnk.navigation3stackcontroller.featureb.FeatureBScreen
import gr.tonygnk.navigation3stackcontroller.home.HomeKey
import gr.tonygnk.navigation3stackcontroller.home.HomeScreen
import gr.tonygnk.navigation3stackcontroller.navigation.NavigationView
import gr.tonygnk.navigation3stackcontroller.navigation.StartupViewModel
import gr.tonygnk.navigation3stackcontroller.ui.theme.Navigation3StackControllerTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val startupViewModel: StartupViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        splashScreen.setKeepOnScreenCondition {
            // Wait until navigation is ready before setting the content
            !startupViewModel.isNavigationReady.value
        }
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        startupViewModel.setDeepLink(intent.dataString)

        lifecycleScope.launch {
            // Additionally, we can also wait here for navigation to be ready before setting the content
            startupViewModel.isNavigationReady.first { it }
            setContent {
                Navigation3StackControllerTheme {
                    NavigationView {
                        entry<HomeKey> { HomeScreen() }
                        entry<FeatureAKey> { FeatureAScreen() }
                        entry<FeatureBKey> { FeatureBScreen() }
                    }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        startupViewModel.handleRuntimeDeepLink(intent.dataString)
    }
}
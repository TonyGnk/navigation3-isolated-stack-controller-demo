package gr.tonygnk.navigation3stackcontroller.navigation

import gr.tonygnk.navigation3stackcontroller.core.navigation.AppNavKey
import gr.tonygnk.navigation3stackcontroller.core.navigation.BackStackController
import gr.tonygnk.navigation3stackcontroller.core.navigation.NavMode
import gr.tonygnk.navigation3stackcontroller.core.navigation.NavigationHandler
import gr.tonygnk.navigation3stackcontroller.featurea.FeatureAKey
import gr.tonygnk.navigation3stackcontroller.featureb.FeatureBKey
import gr.tonygnk.navigation3stackcontroller.home.HomeKey
import javax.inject.Inject

class AppNavigationHandler @Inject constructor(
    private val controller: BackStackController,
) : NavigationHandler {

    override fun isVisible(key: AppNavKey) = controller.isVisible(key)

    override fun navigateUp() = controller.navigateUp()

    override fun navigateToHome() = controller.navigate(HomeKey)

    override fun navigateToFeatureA(mode: NavMode) = controller.navigate(FeatureAKey, mode)

    override fun navigateToFeatureB(mode: NavMode) = controller.navigate(FeatureBKey, mode)

    override fun <T : Any> navigateUpWithResult(result: T, resultKey: String) =
        controller.navigateUpWithResult(result, resultKey)

    override fun buildInitialStack(uri: String?) {
        val deepLinkKey = resolveDeepLinkKey(uri)
        controller.buildInitialStack(
            buildList {
                add(HomeKey)
                deepLinkKey?.let { add(it) }
            },
        )
    }

    override fun handleRuntimeDeepLink(uri: String?) {
        resolveDeepLinkKey(uri)?.let { controller.navigate(it, NavMode.SinglePush) }
    }

    /*
       Try the following adb commands to test deep links:
       adb shell am start -a android.intent.action.VIEW -d "nav3demo://feature-a" gr.tonygnk.navigation3stackcontroller
       adb shell am start -a android.intent.action.VIEW -d "nav3demo://feature-b" gr.tonygnk.navigation3stackcontroller
     */
    private fun resolveDeepLinkKey(uri: String?): AppNavKey? = when {
        uri?.startsWith("$SCHEME://$HOST_FEATURE_A") == true -> FeatureAKey
        uri?.startsWith("$SCHEME://$HOST_FEATURE_B") == true -> FeatureBKey
        else -> null
    }

    companion object {
        private const val SCHEME = "nav3demo"
        private const val HOST_FEATURE_A = "feature-a"
        private const val HOST_FEATURE_B = "feature-b"
    }
}
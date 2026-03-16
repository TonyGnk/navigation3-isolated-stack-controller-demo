package gr.tonygnk.navigation3stackcontroller.core.navigation

interface NavigationHandler {
    fun isVisible(key: AppNavKey): Boolean

    fun navigateUp()

    fun navigateToHome()

    fun navigateToFeatureA(mode: NavMode = NavMode.SinglePush)

    fun navigateToFeatureB(mode: NavMode = NavMode.SinglePush)

    fun <T : Any> navigateUpWithResult(result: T, resultKey: String = result::class.toString())

    fun buildInitialStack(uri: String?)

    fun handleRuntimeDeepLink(uri: String?)
}

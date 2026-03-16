package gr.tonygnk.navigation3stackcontroller.core.navigation

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList

class BackStackController {

    val backStack: SnapshotStateList<AppNavKey> = mutableStateListOf()
    val resultBus = NavigationResultBus()

    fun buildInitialStack(keys: List<AppNavKey>) {
        backStack.clear()
        backStack.addAll(keys)
    }

    fun navigate(key: AppNavKey, mode: NavMode = NavMode.SinglePush) {
        when (mode) {
            NavMode.SinglePush -> {
                if (backStack.lastOrNull() != key) backStack.add(key)
            }
            NavMode.Push -> backStack.add(key)
            NavMode.PopToExisting -> {
                val index = backStack.indexOf(key)
                if (index != -1) {
                    backStack.subList(index + 1, backStack.size).clear()
                } else {
                    backStack.add(key)
                }
            }
            NavMode.MoveToTop -> {
                val index = backStack.indexOf(key)
                if (index != -1) backStack.removeAt(index)
                backStack.add(key)
            }
        }
    }

    fun navigateUp() {
        if (backStack.size > 1) backStack.removeLastOrNull()
    }

    fun isVisible(key: AppNavKey) = backStack.lastOrNull() == key

    fun <T : Any> navigateUpWithResult(result: T, resultKey: String = result::class.toString()) {
        resultBus.sendResultAny(result, resultKey)
        navigateUp()
    }
}

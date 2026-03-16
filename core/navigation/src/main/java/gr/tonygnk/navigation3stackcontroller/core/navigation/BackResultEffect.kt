package gr.tonygnk.navigation3stackcontroller.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

@Composable
inline fun <reified T> BackResultEffect(
    resultKey: String = T::class.toString(),
    resultBus: NavigationResultBus = LocalNavigationResultBus.current,
    crossinline onResult: suspend (T) -> Unit,
) {
    LaunchedEffect(resultKey, resultBus.channelMap[resultKey]) {
        @Suppress("UNCHECKED_CAST")
        resultBus.getResultFlow<T>(resultKey)?.collect { result ->
            onResult(result as T)
        }
    }
}

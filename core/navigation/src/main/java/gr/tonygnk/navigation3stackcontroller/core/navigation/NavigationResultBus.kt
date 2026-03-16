package gr.tonygnk.navigation3stackcontroller.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.Stable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.mutableStateMapOf
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.Channel.Factory.BUFFERED
import kotlinx.coroutines.flow.receiveAsFlow

object LocalNavigationResultBus {
    private val Local: ProvidableCompositionLocal<NavigationResultBus?> =
        compositionLocalOf { null }

    val current: NavigationResultBus
        @Composable
        get() = Local.current
            ?: error("No NavigationResultBus provided. Wrap your NavDisplay inside NavigationView.")

    infix fun provides(bus: NavigationResultBus): ProvidedValue<NavigationResultBus?> =
        Local.provides(bus)
}

@Stable
class NavigationResultBus {
    val channelMap = mutableStateMapOf<String, Channel<Any?>>()

    internal inline fun <reified T> sendResult(
        result: T,
        resultKey: String = T::class.toString(),
    ) = sendResultAny(result as Any, resultKey)

    internal fun sendResultAny(result: Any, resultKey: String) {
        if (!channelMap.contains(resultKey)) {
            channelMap[resultKey] = Channel(
                capacity = BUFFERED,
                onBufferOverflow = BufferOverflow.SUSPEND,
            )
        }
        @Suppress("UNCHECKED_CAST")
        (channelMap[resultKey] as Channel<Any?>).trySend(result)
    }

    inline fun <reified T> getResultFlow(resultKey: String = T::class.toString()) =
        channelMap[resultKey]?.receiveAsFlow()

    inline fun <reified T> removeResult(resultKey: String = T::class.toString()) {
        channelMap.remove(resultKey)
    }
}

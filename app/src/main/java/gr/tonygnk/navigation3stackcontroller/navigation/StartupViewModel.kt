package gr.tonygnk.navigation3stackcontroller.navigation

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import gr.tonygnk.navigation3stackcontroller.core.navigation.NavigationHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class StartupViewModel @Inject constructor(
    private val navigationHandler: NavigationHandler,
) : ViewModel() {

    private val _isNavigationReady = MutableStateFlow(false)
    val isNavigationReady: StateFlow<Boolean> = _isNavigationReady.asStateFlow()

    fun setDeepLink(uri: String?) {
        navigationHandler.buildInitialStack(uri)
        _isNavigationReady.value = true
    }

    fun handleRuntimeDeepLink(uri: String?) {
        navigationHandler.handleRuntimeDeepLink(uri)
    }
}
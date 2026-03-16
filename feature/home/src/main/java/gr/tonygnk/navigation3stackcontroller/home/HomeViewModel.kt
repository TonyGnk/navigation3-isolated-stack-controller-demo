package gr.tonygnk.navigation3stackcontroller.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import gr.tonygnk.navigation3stackcontroller.core.navigation.NavigationHandler
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val navigationHandler: NavigationHandler,
) : ViewModel() {

    var lastResult by mutableStateOf<String?>(null)
        private set

    fun onResultReceived(result: String) {
        lastResult = result
    }

    fun navigateToFeatureA() = navigationHandler.navigateToFeatureA()

    fun navigateToFeatureB() = navigationHandler.navigateToFeatureB()
}

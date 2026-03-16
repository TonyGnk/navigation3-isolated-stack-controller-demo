package gr.tonygnk.navigation3stackcontroller.featurea

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import gr.tonygnk.navigation3stackcontroller.core.navigation.NavMode
import gr.tonygnk.navigation3stackcontroller.core.navigation.NavigationHandler
import javax.inject.Inject

@HiltViewModel
class FeatureAViewModel @Inject constructor(
    private val navigationHandler: NavigationHandler,
) : ViewModel() {

    fun navigateUp() = navigationHandler.navigateUp()

    fun navigateUpWithResult(result: String) = navigationHandler.navigateUpWithResult(result)

    fun navigateToFeatureB(mode: NavMode) = navigationHandler.navigateToFeatureB(mode)
}

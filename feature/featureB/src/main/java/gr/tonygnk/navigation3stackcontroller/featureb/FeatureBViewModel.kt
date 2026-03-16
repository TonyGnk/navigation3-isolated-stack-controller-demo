package gr.tonygnk.navigation3stackcontroller.featureb

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import gr.tonygnk.navigation3stackcontroller.core.navigation.NavigationHandler
import javax.inject.Inject

@HiltViewModel
class FeatureBViewModel @Inject constructor(
    private val navigationHandler: NavigationHandler,
) : ViewModel() {

    fun navigateUp() = navigationHandler.navigateUp()
}

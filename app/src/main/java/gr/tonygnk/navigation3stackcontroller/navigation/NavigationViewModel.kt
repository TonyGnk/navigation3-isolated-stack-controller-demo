package gr.tonygnk.navigation3stackcontroller.navigation

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import gr.tonygnk.navigation3stackcontroller.core.navigation.BackStackController
import javax.inject.Inject

@HiltViewModel
class NavigationViewModel @Inject constructor(
    val controller: BackStackController,
) : ViewModel()

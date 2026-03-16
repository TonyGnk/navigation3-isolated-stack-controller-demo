package gr.tonygnk.navigation3stackcontroller.navigation

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityRetainedComponent
import dagger.hilt.android.scopes.ActivityRetainedScoped
import gr.tonygnk.navigation3stackcontroller.core.navigation.BackStackController
import gr.tonygnk.navigation3stackcontroller.core.navigation.NavigationHandler

@Module
@InstallIn(ActivityRetainedComponent::class)
abstract class NavigationModule {

    @Binds
    @ActivityRetainedScoped
    abstract fun bindNavigationHandler(impl: AppNavigationHandler): NavigationHandler

    companion object {
        @Provides
        @ActivityRetainedScoped
        fun provideBackStackController(): BackStackController = BackStackController()
    }
}

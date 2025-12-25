package app.template.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import app.template.ui.screens.main.MainScreen
import app.template.ui.screens.main.MainScreenViewModel
import app.template.ui.screens.profile.ProfileScreen
import app.template.ui.screens.settings.SettingsScreen
import org.koin.androidx.compose.koinViewModel

@Composable
fun AppNavigation(){
    val backStack = rememberNavBackStack(Main)
    val context = LocalContext.current
    val mainScreenViewModel = koinViewModel<MainScreenViewModel>()

    NavDisplay(
        backStack = backStack,
        entryDecorators = listOf(
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = { key ->
            when(key){
                is Main -> {
                    NavEntry(key = key){
                        MainScreen()
                    }
                }

                is Profile -> {
                    NavEntry(key = key){
                        ProfileScreen()
                    }
                }

                is Settings -> {
                    NavEntry(key = key){
                        SettingsScreen()
                    }
                }

                else -> throw RuntimeException("Invalid NavKey")
            }
        }
    )
}
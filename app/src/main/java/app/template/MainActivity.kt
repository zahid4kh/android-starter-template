package app.template

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import app.template.navigation.AppNavigation
import app.template.ui.theme.AndroidStarterTemplateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidStarterTemplateTheme(dynamicColor = false) {
                AppNavigation()
            }
        }
    }
}
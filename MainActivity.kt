package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.prefs.AppLanguage
import com.example.data.prefs.ThemeMode
import com.example.ui.AcademyViewModel
import com.example.ui.navigation.AcademyApp
import com.example.ui.theme.DawoodzaiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm: AcademyViewModel = viewModel()
            val prefs by vm.userPrefs.collectAsStateWithLifecycle()
            val useDark = when (prefs.themeMode) {
                ThemeMode.DARK -> true
                ThemeMode.LIGHT -> false
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
            }
            DawoodzaiTheme(
                darkTheme = useDark,
                isPashto = prefs.language == AppLanguage.PS
            ) {
                AcademyApp(viewModel = vm)
            }
        }
    }
}

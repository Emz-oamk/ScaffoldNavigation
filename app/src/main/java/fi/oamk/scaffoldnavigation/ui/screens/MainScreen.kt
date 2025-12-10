package fi.oamk.scaffoldnavigation.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import fi.oamk.scaffoldnavigation.ui.components.MainTopAppBar
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier

@Composable
fun MainScreen(navController: NavController) {
    Scaffold(
        topBar = { MainTopAppBar("My App", navController) },
    ) { innerPadding ->
        Text(text = "Home Screen", modifier = Modifier.padding(innerPadding))
    }
}

package com.example.business_card_4.presentation.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.business_card_4.navigation.AppNavigation
import com.example.business_card_4.navigation.DetailRoute
import com.example.business_card_4.presentation.ui.screen.DetailScreen
import com.example.business_card_4.presentation.ui.screen.HomeScreen
import com.example.business_card_4.ui.theme.Business_card_4Theme


@Composable
fun AdaptiveApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier,
) {
    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
            AppNavigation()
        }

        WindowWidthSizeClass.Medium -> {
            WindowMedAndExp()
        }

        WindowWidthSizeClass.Expanded -> {
            WindowMedAndExp()
        }

        else -> AppNavigation()
    }
}

@Composable
fun WindowMedAndExp(){
    Row(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.weight(0.5f)){
            HomeScreen(onNextClick = {})
        }
        Box(modifier = Modifier.weight(0.5f)){
            DetailScreen(onBackClick = {})
        }
    }
}


@Preview(showBackground = true, widthDp = 600, heightDp = 1400)
@Composable
fun CompactPreview() {
    Business_card_4Theme { AdaptiveApp(WindowWidthSizeClass.Compact) }
}

@Preview(showBackground = true, widthDp = 1048, heightDp = 800)
@Composable
fun MediumPreview() {
    Business_card_4Theme { AdaptiveApp(WindowWidthSizeClass.Medium) }
}

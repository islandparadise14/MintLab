package com.mintlab.storybook.ios

import androidx.compose.runtime.Composable
import com.mintlab.coreinject.generated.createAppComponent
import com.mintlab.storybook.navigation.StorybookNavHost
import com.mintlab.storybook.ui.StorybookTheme

@Composable
fun StorybookApp() {
    val component = createAppComponent()
    StorybookTheme(factories = component.viewModelFactories) {
        StorybookNavHost()
    }
}

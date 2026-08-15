package com.mintlab.storybook.web

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.mintlab.coreinject.generated.AppComponent
import com.mintlab.coreinject.generated.create
import com.mintlab.storybook.navigation.impl.StorybookNavHost
import com.mintlab.storybook.ui.StorybookTheme

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    val component = AppComponent::class.create()
    ComposeViewport {
        StorybookTheme(factories = component.viewModelFactories) {
            StorybookNavHost()
        }
    }
}

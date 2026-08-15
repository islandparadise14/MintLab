package com.mintlab.storybook.desktop

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.mintlab.coreinject.generated.AppComponent
import com.mintlab.coreinject.generated.create
import com.mintlab.storybook.navigation.impl.StorybookNavHost
import com.mintlab.storybook.ui.StorybookTheme

fun main() = application {
    val component = AppComponent::class.create()
    Window(onCloseRequest = ::exitApplication, title = "Storybook") {
        StorybookTheme(factories = component.viewModelFactories) {
            StorybookNavHost()
        }
    }
}

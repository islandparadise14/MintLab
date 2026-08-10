package com.mintlab.storybook.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.mintlab.coreinject.LocalViewModelFactories
import com.mintlab.coreinject.ViewModelFactoryMap

@Composable
fun StorybookTheme(
    factories: ViewModelFactoryMap,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(LocalViewModelFactories provides factories) {
        content()
    }
}

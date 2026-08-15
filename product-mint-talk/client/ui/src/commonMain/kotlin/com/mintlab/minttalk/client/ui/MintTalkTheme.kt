package com.mintlab.minttalk.client.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.mintlab.coreinject.LocalViewModelFactories
import com.mintlab.coreinject.ViewModelFactoryMap

@Composable
fun MintTalkTheme(
    factories: ViewModelFactoryMap,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(LocalViewModelFactories provides factories) {
        content()
    }
}

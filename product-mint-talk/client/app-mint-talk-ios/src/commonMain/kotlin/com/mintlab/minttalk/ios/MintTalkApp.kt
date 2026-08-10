package com.mintlab.minttalk.ios

import androidx.compose.runtime.Composable
import com.mintlab.coreinject.generated.createAppComponent
import com.mintlab.minttalk.navigation.MintTalkNavHost
import com.mintlab.minttalk.ui.MintTalkTheme

@Composable
fun MintTalkApp() {
    val component = createAppComponent()
    MintTalkTheme(factories = component.viewModelFactories) {
        MintTalkNavHost()
    }
}

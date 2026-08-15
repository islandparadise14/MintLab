package com.mintlab.minttalk.app.ios

import androidx.compose.runtime.Composable
import com.mintlab.coreinject.generated.createAppComponent
import com.mintlab.minttalk.client.navigation.impl.MintTalkNavHost
import com.mintlab.minttalk.client.ui.MintTalkTheme

@Composable
fun MintTalkApp() {
    val component = createAppComponent()
    MintTalkTheme(factories = component.viewModelFactories) {
        MintTalkNavHost()
    }
}

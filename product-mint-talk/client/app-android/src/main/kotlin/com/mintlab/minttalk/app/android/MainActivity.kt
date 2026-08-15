package com.mintlab.minttalk.app.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mintlab.coreinject.generated.AppComponent
import com.mintlab.coreinject.generated.create
import com.mintlab.minttalk.client.navigation.impl.MintTalkNavHost
import com.mintlab.minttalk.client.ui.MintTalkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val component = AppComponent::class.create()
        setContent {
            MintTalkTheme(factories = component.viewModelFactories) {
                MintTalkNavHost()
            }
        }
    }
}

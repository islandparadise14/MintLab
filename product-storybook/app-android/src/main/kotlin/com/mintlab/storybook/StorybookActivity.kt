package com.mintlab.storybook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mintlab.coreinject.generated.AppComponent
import com.mintlab.coreinject.generated.create
import com.mintlab.storybook.navigation.impl.StorybookNavHost
import com.mintlab.storybook.ui.StorybookTheme

class StorybookActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val component = AppComponent::class.create()
        setContent {
            StorybookTheme(factories = component.viewModelFactories) {
                StorybookNavHost()
            }
        }
    }
}

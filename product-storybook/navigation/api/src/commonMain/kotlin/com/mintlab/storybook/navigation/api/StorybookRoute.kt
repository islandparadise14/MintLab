package com.mintlab.storybook.navigation.api

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface StorybookRoute : NavKey {
    @Serializable
    data object Home : StorybookRoute

    @Serializable
    data class Detail(val itemName: String) : StorybookRoute
}

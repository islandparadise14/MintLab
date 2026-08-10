package com.mintlab.coreinject

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlin.reflect.KClass

typealias ViewModelFactory = () -> ViewModel
typealias ViewModelFactoryMap = Map<KClass<out ViewModel>, ViewModelFactory>

val LocalViewModelFactories = compositionLocalOf<ViewModelFactoryMap> { emptyMap() }

@Composable
inline fun <reified VM : ViewModel> injectViewModel(
    viewModelStoreOwner: ViewModelStoreOwner = checkNotNull(LocalViewModelStoreOwner.current) {
        "No ViewModelStoreOwner found. Provide one via LocalViewModelStoreOwner or use navigation."
    },
    key: String? = null,
): VM {
    val factory = LocalViewModelFactories.current[VM::class]
        ?: error("No factory registered for ${VM::class.simpleName}. Add @IntoMap binding to your Component.")
    return viewModel(viewModelStoreOwner = viewModelStoreOwner, key = key) {
        @Suppress("UNCHECKED_CAST")
        factory() as VM
    }
}


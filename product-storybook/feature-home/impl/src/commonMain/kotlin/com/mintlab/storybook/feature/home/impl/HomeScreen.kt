package com.mintlab.storybook.feature.home.impl

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

private val storybookItems = listOf(
    "Button",
    "TextField",
    "Card",
    "TopAppBar",
    "BottomNavigationBar",
    "Dialog",
    "Snackbar",
    "Chip",
    "Slider",
    "Switch",
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onNavigateToDetail: (String) -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Storybook") }) },
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(storybookItems) { name ->
                ListItem(
                    headlineContent = { Text(name) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigateToDetail(name) },
                )
                HorizontalDivider()
            }
        }
    }
}

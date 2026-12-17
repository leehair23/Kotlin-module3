package com.example.module_practice_3.ui_practice1_to_practice6.components.demo

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AdaptiveLayout(
    windowWidthSizeClass: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    when (windowWidthSizeClass) {
        WindowWidthSizeClass.Compact -> {
            // One column: stacked
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                LeftPane(modifier = Modifier.fillMaxWidth())
                RightPane(modifier = Modifier.fillMaxWidth())
            }
        }
        WindowWidthSizeClass.Medium,
        WindowWidthSizeClass.Expanded -> {
            // Two columns: list left, details right
            Row(
                modifier = modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                LeftPane(modifier = Modifier.weight(1f))
                RightPane(modifier = Modifier.weight(1f))
            }
        }
        else -> {
            // Fallback to compact
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                LeftPane(modifier = Modifier.fillMaxWidth())
                RightPane(modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Composable
private fun LeftPane(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Left Pane (List)",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "On compact width this is shown above the details.",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
private fun RightPane(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Right Pane (Details)",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "On Medium/Expanded width this pane sits to the right of the list.",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

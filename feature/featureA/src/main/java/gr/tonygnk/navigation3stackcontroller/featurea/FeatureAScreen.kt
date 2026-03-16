package gr.tonygnk.navigation3stackcontroller.featurea

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import gr.tonygnk.navigation3stackcontroller.core.navigation.NavMode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeatureAScreen() {
    val viewModel = hiltViewModel<FeatureAViewModel>()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Feature A") },
                navigationIcon = {
                    IconButton(onClick = viewModel::navigateUp) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        ) {
            Text("Feature A", style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = { viewModel.navigateUpWithResult("Hello from Feature A!") },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Go back with result")
            }
            Text("Navigate to Feature B with:", style = MaterialTheme.typography.labelLarge)
            NavMode.entries.forEach { mode ->
                OutlinedButton(
                    onClick = { viewModel.navigateToFeatureB(mode) },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(mode.name)
                }
            }
        }
    }
}
package gr.tonygnk.navigation3stackcontroller.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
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
import gr.tonygnk.navigation3stackcontroller.core.navigation.BackResultEffect

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    val viewModel = hiltViewModel<HomeViewModel>()

    BackResultEffect<String> { result ->
        viewModel.onResultReceived(result)
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Stack Controller Demo") })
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
            Text("Home", style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(8.dp))

            viewModel.lastResult?.let { result ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Result from Feature A: \"$result\"",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }

            Text("Navigate to:", style = MaterialTheme.typography.labelLarge)
            Button(
                onClick = viewModel::navigateToFeatureA,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Feature A")
            }
            OutlinedButton(
                onClick = viewModel::navigateToFeatureB,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Feature B")
            }
        }
    }
}
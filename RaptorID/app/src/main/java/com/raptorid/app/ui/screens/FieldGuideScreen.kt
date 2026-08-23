package com.raptorid.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.raptorid.app.data.Raptor
import com.raptorid.app.data.RaptorRepository
import com.raptorid.app.ui.components.RaptorSilhouette

@Composable
fun FieldGuideScreen(onRaptorSelected: (Raptor) -> Unit) {
    var query by remember { mutableStateOf("") }
    val raptors = remember(query) {
        if (query.isBlank()) {
            RaptorRepository.all
        } else {
            RaptorRepository.all.filter {
                it.commonName.contains(query, ignoreCase = true) ||
                    it.scientificName.contains(query, ignoreCase = true) ||
                    it.family.label.contains(query, ignoreCase = true)
            }
        }.sortedBy { it.commonName }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Field Guide") }) },
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Search by name or family") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
            )
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize(),
            ) {
                items(raptors, key = { it.id }) { raptor ->
                    RaptorListRow(raptor, onClick = { onRaptorSelected(raptor) })
                }
            }
        }
    }
}

@Composable
private fun RaptorListRow(raptor: Raptor, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            RaptorSilhouette()
            Column {
                Text(raptor.commonName, style = MaterialTheme.typography.titleMedium)
                Text(
                    raptor.scientificName,
                    style = MaterialTheme.typography.bodyMedium,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                )
                Text(
                    "${raptor.family.label} • ${raptor.size.label}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

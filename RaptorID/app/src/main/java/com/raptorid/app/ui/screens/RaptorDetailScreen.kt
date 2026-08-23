package com.raptorid.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import com.raptorid.app.data.Raptor
import com.raptorid.app.data.RaptorRepository
import com.raptorid.app.ui.components.RaptorSilhouette

@Composable
fun RaptorDetailScreen(raptor: Raptor, onBack: () -> Unit, onOpenSimilar: (Raptor) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(raptor.commonName) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
    ) { padding ->
        LazyColumn(
            contentPadding = padding,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Row(
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.padding(top = 12.dp),
                ) {
                    RaptorSilhouette(size = 88.dp)
                    Column {
                        Text(raptor.scientificName, style = MaterialTheme.typography.bodyLarge, fontStyle = FontStyle.Italic)
                        Text(
                            "${raptor.family.label} • ${raptor.size.label}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
            item { SectionCard(title = "At a glance", body = raptor.summary) }
            item {
                SectionCard(
                    title = "Where & when",
                    body = raptor.habitats.joinToString(", ") { it.label } +
                        "\n${raptor.activityPeriod.label}",
                )
            }
            item {
                SectionCard(
                    title = "Flight style",
                    body = raptor.flightStyles.joinToString("\n") { "• ${it.label}" },
                )
            }
            if (raptor.keyFeatures.isNotEmpty()) {
                item {
                    SectionCard(
                        title = "Key features",
                        body = raptor.keyFeatures.joinToString("\n") { "• ${it.label}" },
                    )
                }
            }
            if (raptor.similarSpecies.isNotEmpty()) {
                item {
                    Text("Commonly confused with", style = MaterialTheme.typography.titleMedium)
                }
                items(raptor.similarSpecies.entries.toList()) { (similarId, tip) ->
                    val similar = RaptorRepository.byId(similarId)
                    Card(
                        onClick = { similar?.let(onOpenSimilar) },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                similar?.commonName ?: similarId,
                                style = MaterialTheme.typography.titleMedium,
                            )
                            Text(tip, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
            item { androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun SectionCard(title: String, body: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(body, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 4.dp))
        }
    }
}

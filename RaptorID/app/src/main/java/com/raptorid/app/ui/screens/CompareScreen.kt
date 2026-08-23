package com.raptorid.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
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
fun CompareScreen() {
    val raptors = remember { RaptorRepository.all.sortedBy { it.commonName } }
    var first by remember { mutableStateOf(raptors.getOrNull(0)) }
    var second by remember { mutableStateOf(raptors.getOrNull(1)) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Compare two raptors") }) },
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp).fillMaxSize()) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                RaptorPicker("First bird", raptors, first, onSelected = { first = it }, modifier = Modifier.weight(1f))
                RaptorPicker("Second bird", raptors, second, onSelected = { second = it }, modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(16.dp))
            val a = first
            val b = second
            if (a != null && b != null) {
                if (a.id == b.id) {
                    Text(
                        "Pick two different species to compare.",
                        style = MaterialTheme.typography.bodyLarge,
                    )
                } else {
                    ComparisonBody(a, b)
                }
            }
        }
    }
}

@Composable
private fun RaptorPicker(
    label: String,
    raptors: List<Raptor>,
    selected: Raptor?,
    onSelected: (Raptor) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }, modifier = modifier) {
        TextField(
            value = selected?.commonName ?: "",
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor().fillMaxWidth(),
        )
        androidx.compose.material3.ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            raptors.forEach { raptor ->
                DropdownMenuItem(
                    text = { Text(raptor.commonName) },
                    onClick = {
                        onSelected(raptor)
                        expanded = false
                    },
                )
            }
        }
    }
}

@Composable
private fun ComparisonBody(a: Raptor, b: Raptor) {
    val tip = a.similarSpecies[b.id] ?: b.similarSpecies[a.id]
    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth(),
            ) {
                RaptorSilhouette()
                Text("vs", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(top = 16.dp))
                RaptorSilhouette()
            }
        }
        if (tip != null) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("How to tell them apart", style = MaterialTheme.typography.titleMedium)
                        Text(tip, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 4.dp))
                    }
                }
            }
        }
        item { ComparisonRow("Family", a.family.label, b.family.label) }
        item { ComparisonRow("Size", a.size.label, b.size.label) }
        item { ComparisonRow("Active", a.activityPeriod.label, b.activityPeriod.label) }
        item {
            ComparisonRow(
                "Habitat",
                a.habitats.joinToString(", ") { it.label },
                b.habitats.joinToString(", ") { it.label },
            )
        }
        item {
            ComparisonRow(
                "Flight",
                a.flightStyles.joinToString(", ") { it.label },
                b.flightStyles.joinToString(", ") { it.label },
            )
        }
        item {
            ComparisonRow(
                "Colour",
                a.colorPatterns.joinToString(", ") { it.label },
                b.colorPatterns.joinToString(", ") { it.label },
            )
        }
        item {
            ComparisonRow(
                "Key features",
                a.keyFeatures.joinToString(", ") { it.label }.ifBlank { "—" },
                b.keyFeatures.joinToString(", ") { it.label }.ifBlank { "—" },
            )
        }
    }
}

@Composable
private fun ComparisonRow(label: String, aValue: String, bValue: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(label, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            Row(modifier = Modifier.padding(top = 4.dp)) {
                Text(aValue, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                Text(bValue, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
            }
        }
    }
}

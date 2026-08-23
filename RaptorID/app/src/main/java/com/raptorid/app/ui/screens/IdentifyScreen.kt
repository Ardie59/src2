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
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.raptorid.app.data.Raptor
import com.raptorid.app.identify.IdentificationQuestion
import com.raptorid.app.identify.IdentificationResult
import com.raptorid.app.identify.IdentifyViewModel
import com.raptorid.app.ui.components.ConfidenceBadge
import com.raptorid.app.ui.components.RaptorSilhouette

@Composable
fun IdentifyScreen(
    onOpenRaptor: (Raptor) -> Unit,
    viewModel: IdentifyViewModel = viewModel(),
) {
    val results = viewModel.results

    Scaffold(
        topBar = { TopAppBar(title = { Text(if (results == null) "Identify a raptor" else "Your best matches") }) },
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            if (results == null) {
                WizardStep(viewModel)
            } else {
                ResultsList(results, onOpenRaptor = onOpenRaptor, onRestart = viewModel::restart)
            }
        }
    }
}

@Composable
private fun WizardStep(viewModel: IdentifyViewModel) {
    val question = viewModel.questions[viewModel.currentStep]
    val selected = viewModel.selectionsFor(question)

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        LinearProgressIndicator(
            progress = { (viewModel.currentStep + 1f) / viewModel.totalSteps },
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "Step ${viewModel.currentStep + 1} of ${viewModel.totalSteps}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(question.prompt, style = MaterialTheme.typography.headlineMedium)
        if (question.allowMultiple) {
            Text(
                "Select any that apply, or none if you're not sure",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(modifier = Modifier.height(16.dp))

        val options = optionsFor(question)
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .then(if (!question.allowMultiple) Modifier.selectableGroup() else Modifier),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(options) { option ->
                OptionRow(
                    label = option.label,
                    checked = selected.contains(option.value),
                    multiSelect = question.allowMultiple,
                    onToggle = { viewModel.toggleOption(question, option.value) },
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            TextButton(onClick = { viewModel.goBack() }, enabled = viewModel.currentStep > 0) {
                Text("Back")
            }
            Button(onClick = viewModel::goNext) {
                Text(if (viewModel.currentStep == viewModel.totalSteps - 1) "See results" else "Next")
            }
        }
    }
}

private data class Option(val value: Any, val label: String)

private fun optionsFor(question: IdentificationQuestion): List<Option> = when (question) {
    is IdentificationQuestion.WhenSeen -> question.options.map { Option(it.value, it.label) }
    is IdentificationQuestion.Size -> question.options.map { Option(it.value, it.label) }
    is IdentificationQuestion.WhereSeen -> question.options.map { Option(it.value, it.label) }
    is IdentificationQuestion.Flight -> question.options.map { Option(it.value, it.label) }
    is IdentificationQuestion.Color -> question.options.map { Option(it.value, it.label) }
    is IdentificationQuestion.Features -> question.options.map { Option(it.value, it.label) }
}

@Composable
private fun OptionRow(label: String, checked: Boolean, multiSelect: Boolean, onToggle: () -> Unit) {
    val modifier = if (multiSelect) {
        Modifier.toggleable(value = checked, onValueChange = { onToggle() })
    } else {
        Modifier.selectable(selected = checked, onClick = onToggle)
    }
    Card(
        colors = CardDefaults.cardColors(
            containerColor = if (checked) {
                MaterialTheme.colorScheme.primaryContainer
            } else {
                MaterialTheme.colorScheme.surfaceVariant
            },
        ),
        modifier = Modifier.fillMaxWidth().then(modifier),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(12.dp),
        ) {
            if (multiSelect) {
                Checkbox(checked = checked, onCheckedChange = null)
            } else {
                RadioButton(selected = checked, onClick = null)
            }
            Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(start = 8.dp))
        }
    }
}

@Composable
private fun ResultsList(
    results: List<IdentificationResult>,
    onOpenRaptor: (Raptor) -> Unit,
    onRestart: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.weight(1f).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = 12.dp),
        ) {
            val top = results.take(10)
            items(top) { result ->
                Card(
                    onClick = { onOpenRaptor(result.raptor) },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.padding(12.dp),
                    ) {
                        RaptorSilhouette()
                        Column(modifier = Modifier.weight(1f)) {
                            Text(result.raptor.commonName, style = MaterialTheme.typography.titleMedium)
                            Text(
                                result.raptor.family.label,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            ConfidenceBadge(result.confidencePercent)
                        }
                    }
                }
            }
        }
        OutlinedButton(
            onClick = onRestart,
            modifier = Modifier.fillMaxWidth().padding(16.dp),
        ) {
            Text("Start over")
        }
    }
}

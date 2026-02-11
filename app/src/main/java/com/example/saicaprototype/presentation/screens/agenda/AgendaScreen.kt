package com.example.saicaprototype.presentation.screens.agenda

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.saicaprototype.domain.model.AgendaItem
import com.example.saicaprototype.presentation.viewmodel.AgendaViewModel
import java.time.format.DateTimeFormatter

@Composable
fun AgendaScreen(
    modifier: Modifier = Modifier,
    viewModel: AgendaViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Box(modifier = modifier.fillMaxSize().padding(16.dp)) {
        when {
            state.isLoading -> CircularProgressIndicator()
            state.errorMessage != null -> Text(state.errorMessage!!, style = MaterialTheme.typography.bodyLarge)
            else -> AgendaList(state.items)
        }
    }
}

@Composable
private fun AgendaList(items: List<AgendaItem>) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        items(items) { item -> AgendaCard(item) }
    }
}

@Composable
private fun AgendaCard(item: AgendaItem) {
    val dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(item.title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(6.dp))
            Text(
                "${item.start.format(dateFormatter)} · ${item.start.format(timeFormatter)} - ${item.end.format(timeFormatter)}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(item.location, style = MaterialTheme.typography.bodyMedium)
            item.description?.let {
                Spacer(Modifier.height(8.dp))
                Text(it, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

package com.example.strays

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class CasesActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CasesScreen { selectedCase ->
                val intent = Intent(this, DetailActivity::class.java)
                intent.putExtra("animal", selectedCase.animal)
                intent.putExtra("condition", selectedCase.condition)
                intent.putExtra("location", selectedCase.location)
                intent.putExtra("status", selectedCase.status)
                startActivity(intent)
            }
        }
    }
}

data class AnimalCase(
    val animal: String,
    val condition: String,
    val location: String,
    val status: String
)

@Composable
fun CasesScreen(onCaseClick: (AnimalCase) -> Unit) {

    val cases = listOf(
        AnimalCase("Dog", "Injured", "Sector 12", "Open"),
        AnimalCase("Cat", "Hungry", "Market Area", "Helping"),
        AnimalCase("Dog", "Lost", "Bus Stand", "Resolved")
    )

    LazyColumn(
        modifier = Modifier.padding(16.dp)
    ) {
        items(cases) { case ->
            CaseCard(case, onCaseClick)
        }
    }
}

@Composable
fun CaseCard(case: AnimalCase, onClick: (AnimalCase) -> Unit) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick(case) },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = "${case.animal} • ${case.condition}",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(text = case.location)

            Spacer(modifier = Modifier.height(8.dp))

            AssistChip(
                onClick = {},
                label = { Text(case.status) }
            )
        }
    }
}

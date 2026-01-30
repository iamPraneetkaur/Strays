package com.example.strays

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class ReportActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ReportScreen(this) }
    }
}
fun submitReportAndExit(context: ReportActivity) {
    val intent = Intent(context, ThankYouActivity::class.java)
    intent.putExtra("status", "Help Requested")
    context.startActivity(intent)
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportScreen(context: ReportActivity) {

    var animal by remember { mutableStateOf("Dog") }
    var condition by remember { mutableStateOf("Injured") }
    var location by remember { mutableStateOf("") }

    val animalOptions = listOf("Dog", "Cat", "Other")
    val conditionOptions = listOf("Injured", "Hungry", "Lost")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF1F4))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Report a Stray", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(20.dp))

        DropdownField("Animal Type", animalOptions, animal) { animal = it }

        Spacer(modifier = Modifier.height(12.dp))

        DropdownField("Condition", conditionOptions, condition) { condition = it }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = location,
            onValueChange = { location = it },
            label = { Text("Location") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("Nearby NGOs", style = MaterialTheme.typography.titleMedium)

        NgoActionCard("Paws Care", "9876543210", animal, condition, location, context)
        NgoActionCard("Animal Rescue Trust", "9123456789", animal, condition, location, context)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownField(
    label: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it }
    ) {
        OutlinedTextField(
            value = selected,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach {
                DropdownMenuItem(
                    text = { Text(it) },
                    onClick = {
                        onSelect(it)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun NgoActionCard(
    name: String,
    phone: String,
    animal: String,
    condition: String,
    location: String,
    context: ReportActivity
) {

    val message =
        "Stray Alert: $animal seen at $location. Condition: $condition. Need assistance."

    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFE4EC)),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Column(Modifier.padding(12.dp)) {

            Text(name, style = MaterialTheme.typography.titleMedium)

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "📞 Call",
                    modifier = Modifier.clickable {
                        val dial = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
                        context.startActivity(dial)
                        submitReportAndExit(context)
                    }
                )

                Divider(
                    modifier = Modifier
                        .height(20.dp)
                        .width(1.dp),
                    color = Color.LightGray
                )

                Text(
                    text = "💬 SMS",
                    modifier = Modifier.clickable {
                        val sms = Intent(Intent.ACTION_VIEW, Uri.parse("sms:$phone"))
                        sms.putExtra("sms_body", message)
                        context.startActivity(sms)
                        submitReportAndExit(context)
                    }
                )


                Divider(
                    modifier = Modifier
                        .height(20.dp)
                        .width(1.dp),
                    color = Color.LightGray
                )

                Text(
                    text = "📍 Map",
                    modifier = Modifier.clickable {
                        val map = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=$location"))
                        context.startActivity(map)
                        submitReportAndExit(context)
                    }
                )
            }
        }
    }
}

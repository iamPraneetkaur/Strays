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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val animal = intent.getStringExtra("animal") ?: ""
        val condition = intent.getStringExtra("condition") ?: ""
        val location = intent.getStringExtra("location") ?: ""

        setContent {
            DetailScreen(animal, condition, location, this)
        }
    }
}

@Composable
fun DetailScreen(animal: String, condition: String, location: String, context: DetailActivity) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF1F4))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFE4EC)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("$animal • $condition", style = MaterialTheme.typography.headlineSmall)
                Spacer(modifier = Modifier.height(6.dp))
                Text("Location: $location")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Nearby NGOs", style = MaterialTheme.typography.titleMedium)

        DetailNgoCard("Paws Care", "9876543210", location, context)
        DetailNgoCard("Animal Rescue Trust", "9123456789", location, context)

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                context.startActivity(Intent(context, ThankYouActivity::class.java))
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF06292))
        ) {
            Text("I Helped This Animal")
        }
    }
}

@Composable
fun DetailNgoCard(name: String, phone: String, location: String, context: DetailActivity) {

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
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Text("📞 Call", color = Color(0xFFE57373), modifier = Modifier.clickable {
                    val dial = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
                    context.startActivity(dial)
                })

                Text("📍 Map", color = Color(0xFFE57373), modifier = Modifier.clickable {
                    val map = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=$location"))
                    context.startActivity(map)
                })
            }
        }
    }
}

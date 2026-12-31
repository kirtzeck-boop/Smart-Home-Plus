
package de.smarthome.plus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.ExperimentalMaterial3Api


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                SmartHomeScreen()
            }
        }
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun SmartHomeScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Smart Home Plus")
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                "Dein Zuhause auf einen Blick",
                fontSize = 22.sp
            )

            StatusCard(
                "PV-Anlage",
                "Sigen",
                "Noch nicht verbunden"
            )

            StatusCard(
                "Batteriespeicher",
                "15 kWh geplant",
                "Noch nicht verbunden"
            )

            StatusCard(
                "Stromverbrauch",
                "Shelly",
                "Warte auf Verbindung"
            )

            StatusCard(
                "Smart Home",
                "Home Assistant",
                "Noch nicht verbunden"
            )

            StatusCard(
                "Fernzugriff",
                "FRITZ!Box VPN",
                "Nicht verbunden"
            )

            Text(
                "Verbindungen",
                fontSize = 20.sp
            )

            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Geräte verbinden")
            }

            OutlinedButton(
                onClick = {},
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Einstellungen")
            }

            Text(
                "Smart Home Plus · Version 1.0",
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun StatusCard(
    title: String,
    subtitle: String,
    status: String
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(title, fontSize = 19.sp)
            Text(subtitle)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                status,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}

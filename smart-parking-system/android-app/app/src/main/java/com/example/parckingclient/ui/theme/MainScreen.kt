package com.example.parckingclient.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.parckingclient.modelView.TcpViewModel

/**
 * Controls the state for which screen will be showed
 *
 * @param tcpViewModel controls the state for which screen will be showed
 *
 * @author Bilal Al Jandly
 * @author Ali Akartei
 *
 * @edited Mohammad Mecabih
 * @edited Said Moussa Isman
 * @edited Mustifa Khalid
 */

@Composable
fun AppContent(tcpViewModel: TcpViewModel = TcpViewModel()) {
    // vi sätter show drive screen som false så att main screen visas av default
    var showDriveScreen by remember { mutableStateOf(false) }

    if (showDriveScreen) { // om drive screen sätts som true så visas den
        DriveScreen(tcpViewModel, onBackClick = { showDriveScreen = false })
    } else {
        MainScreen(tcpViewModel, onDriveClick = { showDriveScreen = true })
    }
}

/**
 * The main screen that shows main screen UI
 *
 * @param tcpViewModel controls the state UI Components
 * @param onDriveClick the method used to go to the drive screen
 *
 * @author Bilal Al Jandly
 * @author Ali Akartei
 *
 * @edited Mohammad Mecabih
 * @edited Said Moussa Isman
 * @edited Mustifa Khalid
 */
@Composable
fun MainScreen(tcpViewModel: TcpViewModel, onDriveClick: () -> Unit) {
    val isConnected = tcpViewModel.isConnected
    val spots by tcpViewModel._spots

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "TCP Client",
            style = MaterialTheme.typography.headlineMedium
        )

        Button(onClick = { onDriveClick() }) { // sätter onDriveclick som true om tryckt
            Text("Drive") // knapp namn
        }

        // Server IP and Port
        OutlinedTextField(
            value = tcpViewModel.serverIp,
            onValueChange = { tcpViewModel.serverIp = it },
            label = { Text("Server IP") },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isConnected
        )

        OutlinedTextField(
            value = tcpViewModel.serverPort,
            onValueChange = { tcpViewModel.serverPort = it },
            label = { Text("Server Port") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            enabled = !isConnected
        )

        // Connection status
        Text(
            text = tcpViewModel.connectionStatus,
            color = if (isConnected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
        )

        // Connect/Disconnect button
        Button(
            onClick = { if (isConnected) tcpViewModel.disconnect() else tcpViewModel.connect() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isConnected) "Disconnect" else "Connect")
        }

        Divider(modifier = Modifier.padding(vertical = 8.dp))


        if (isConnected) {
            val finnsLedigPlats = spots.any { !it.isOccupied }

            Button(
                onClick = {
                    tcpViewModel.sendMessage("Park;Open")
                },
                enabled = finnsLedigPlats,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Text("Öppna bommen")
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    "Parkeringsstatus",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                val rows = spots.chunked(3) // Gruppera platserna i rader om 3
                for (row in rows) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {
                        for (spot in row) {
                            val color = if (spot.isOccupied) Color.Red else Color.Green
                            val status = if (spot.isOccupied) "Upptagen" else "Ledig"

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .aspectRatio(1f) // Gör rutan kvadratisk
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(color)
                                    .padding(12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "Plats ${spot.id + 1}\n$status",
                                    color = Color.White,
                                    textAlign = TextAlign.Center,
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ParckingClientTheme {
        AppContent()
    }
}

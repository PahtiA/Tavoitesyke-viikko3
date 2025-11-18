package com.example.tavoitesyke

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tavoitesyke.ui.theme.TavoitesykeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TavoitesykeTheme {
                Scaffold(modifier = Modifier.fillMaxWidth()) { innerPadding ->
                    TavoitesykeApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun TavoitesykeApp(modifier: Modifier = Modifier) {

    var ageInput by remember { mutableStateOf("") }
    val age = ageInput.toIntOrNull() ?: 0

    val upper = if (age > 0) (220 - age) * 0.85 else 0.0
    val lower = if (age > 0) (220 - age) * 0.65 else 0.0

    val upperFormatted = String.format("%.2f", upper)
    val lowerFormatted = String.format("%.2f", lower)

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        TextField(
            value = ageInput,
            onValueChange = { ageInput = it },
            label = { Text(text = "Ikä") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Tavoitesykkeesi on $lowerFormatted - $upperFormatted",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTavoitesyke() {
    TavoitesykeTheme {
        TavoitesykeApp()
    }
}

package ci.nsu.moble.main

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ci.nsu.moble.main.ui.theme.PracticeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ColorPickerScreen()
                }
            }
        }
    }
}

private val colorsMap = mapOf(
    "Red" to Color.Red,
    "Orange" to Color(0xFFFFA500),
    "Yellow" to Color.Yellow,
    "Green" to Color.Green,
    "Blue" to Color.Blue,
    "Indigo" to Color(0xFF4B0082),
    "Violet" to Color(0xFFEE82EE)
)

private const val TAG = "ColorPickerApp"

@Composable
fun ColorPickerScreen() {
    var userInput by remember { mutableStateOf("") }
    var currentButtonColor by remember { mutableStateOf(Color.Gray) }
    var isColorFound by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = userInput,
                onValueChange = { userInput = it },
                label = { Text("Введите название цвета") },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Например: Red, Green, Blue") }
            )

            Button(
                onClick = {
                    val searchedColor = colorsMap[userInput]
                    if (searchedColor != null) {
                        currentButtonColor = searchedColor
                        isColorFound = true
                        Log.d(TAG, "Цвет '${userInput}' найден и применён")
                    } else {
                        isColorFound = false
                        currentButtonColor = Color.Gray
                        Log.e(TAG, "Цвет '${userInput}' не найден в доступной палитре")
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isColorFound) currentButtonColor else Color.Gray
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Применить цвет",
                    color = if (isColorFound && currentButtonColor.toArgb() == Color.Yellow.toArgb() ||
                        currentButtonColor.toArgb() == Color(0xFFFFA500).toArgb() ||
                        currentButtonColor.toArgb() == Color(0xFFEE82EE).toArgb()) Color.Black else Color.White
                )
            }

            Text(
                text = "Доступная палитра цветов:",
                style = MaterialTheme.typography.titleMedium
            )

            ColorPaletteList(colorsMap = colorsMap)
        }
    }
}

@Composable
fun ColorPaletteList(colorsMap: Map<String, Color>) {
    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(colorsMap.toList()) { (colorName, colorValue) ->
            ColorItem(
                colorName = colorName,
                color = colorValue
            )
        }
    }
}

@Composable
fun ColorItem(colorName: String, color: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .background(
                color = color,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 16.dp),
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
    ) {
        Text(
            text = colorName,
            color = if (color == Color.Yellow || color == Color(0xFFFFA500) || color == Color(0xFFEE82EE))
                Color.Black else Color.White
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ColorPickerScreenPreview() {
    PracticeTheme {
        ColorPickerScreen()
    }
}


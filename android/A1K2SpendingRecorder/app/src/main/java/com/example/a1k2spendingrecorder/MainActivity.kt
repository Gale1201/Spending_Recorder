package com.example.a1k2spendingrecorder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.a1k2spendingrecorder.ui.theme.A1K2SpendingRecorderTheme
import kotlin.math.sin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val gradientCol = listOf<Color>(
                Color(70,70,170),
                Color(90, 90, 240),
                Color(190,190,255)
            )
            A1K2SpendingRecorderTheme {
                Box(modifier = Modifier.fillMaxSize().background(Color(170,170,170)))
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Greeting("World")

                    RoundedBox(
                        height = 160,
                        borderColor = gradientCol,
                        borderWidth = 3,
                        padding = 3,
                        alignment = Alignment.BottomCenter,
                        text = listOf("Budget Left This Week: ", "RM 180.00"),
                        textModifier = listOf(
                            Modifier.padding(horizontal = 10.dp).height(20.dp).width(250.dp),
                            Modifier.padding(horizontal = 10.dp).height(32.dp)
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    val gradientCol = listOf<Color>(
        Color(70,70,170),
        Color(90, 90, 240),
        Color(190,190,255)
    )
    A1K2SpendingRecorderTheme {
        Box(modifier = Modifier.fillMaxSize().background(Color(170,170,170)))
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Greeting("World")

            RoundedBox(
                height = 160,
                borderColor = gradientCol,
                borderWidth = 3,
                padding = 3,
                alignment = Alignment.BottomCenter,
                text = listOf("Budget Left This Week: ", "RM 180.00"),
                textModifier = listOf(
                    Modifier.padding(horizontal = 10.dp).height(20.dp).width(250.dp),
                    Modifier.padding(horizontal = 10.dp).height(32.dp)
                )
            )
        }
    }
}

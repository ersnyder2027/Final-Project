package com.example.finalproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.finalproject.ui.theme.FinalProjectTheme
import kotlinx.coroutines.Job
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinalProjectTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BoxScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun BoxScreen(modifier: Modifier = Modifier) {
    var color1 by remember { mutableStateOf(Color.Red) }
    var color2 by remember { mutableStateOf(Color.Yellow) }
    var color3 by remember { mutableStateOf(Color.Blue) }
    var color4 by remember { mutableStateOf(Color.Green) }
    var isRunning by remember { mutableStateOf(false) }
    var isRandom by remember { mutableStateOf(false) }
    var lightingJob: Job? by remember { mutableStateOf(null) }
    val coroutine = rememberCoroutineScope()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxSize().background(Color.Black)
    ) {
        Row {
            Box(modifier = Modifier.height(250.dp).width(170.dp).padding(8.dp).background(color1))
            Box(modifier = Modifier.height(250.dp).width(170.dp).padding(8.dp).background(color2))
        }
        Row {
            Box(modifier = Modifier.height(250.dp).width(170.dp).padding(8.dp).background(color3))
            Box(modifier = Modifier.height(250.dp).width(170.dp).padding(8.dp).background(color4))
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        ) {
            Button(onClick = {
                if (isRunning) {
                    isRunning = false
                    lightingJob?.cancel()
                    color1 = Color.Red
                    color2 = Color.Yellow
                    color3 = Color.Blue
                    color4 = Color.Green
                } else {
                    isRunning = true
                    lightingJob = coroutine.launch {
                        val colors = listOf(
                            { c: Color -> color1 = c },
                            { c: Color -> color2 = c },
                            { c: Color -> color3 = c },
                            { c: Color -> color4 = c }
                        )
                        val originals = listOf(Color.Red, Color.Yellow, Color.Blue, Color.Green)
                        var index = 0
                        while (true) {
                            val i = if (isRandom) (0..3).random() else index % 4
                            colors[i](Color.White)
                            delay(750)
                            colors[i](originals[i])
                            delay(1000)
                            index++
                        }
                    }
                }
            }) {
                Text(if (isRunning) "Stop" else "Start")
            }
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        ){
            Spacer(modifier = Modifier.width(16.dp))
            Checkbox(checked = isRandom, onCheckedChange = { isRandom = it })
            Text("Randomize?", color = Color.White)
        }
    }
}
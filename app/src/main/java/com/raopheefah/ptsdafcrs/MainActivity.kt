package com.raopheefah.ptsdafcrs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.clickable
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

sealed class Screen {
    object Home : Screen()
    object FeelWhere : Screen()
    object FeelNotice : Screen()
    object FeelDone : Screen()
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.safeDrawingPadding()) {
                    AppRoot()
                }
            }
        }
    }
}

@Composable
fun AppRoot() {
    var screen by remember { mutableStateOf<Screen>(Screen.Home) }

    when (screen) {
        Screen.Home -> HomeScreen(onFeelClick = { screen = Screen.FeelWhere })
        Screen.FeelWhere -> FeelWhereScreen(onNext = { screen = Screen.FeelNotice })
        Screen.FeelNotice -> FeelNoticeScreen(onDone = { screen = Screen.FeelDone })
        Screen.FeelDone -> FeelDoneScreen(onClose = { screen = Screen.Home })
    }
}

@Composable
fun HomeScreen(onFeelClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(Modifier.height(40.dp))
        Text("Как ты сейчас?", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(24.dp))
        Button(onClick = onFeelClick, modifier = Modifier.fillMaxWidth()) {
            Text("Я чувствую")
        }
    }
}

@Composable
fun FeelWhereScreen(onNext: () -> Unit) {
    val items = listOf(
        "обе стопы стоят на полу",
        "сидишь",
        "лежишь",
        "тепло тебе или холодно",
        "что ты видишь вокруг себя"
    )
    val checked = remember { mutableStateMapOf<Int, Boolean>() }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("Где ты сейчас?", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(items.size) { idx ->
                val isChecked = checked[idx] ?: false
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isChecked) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant)
                        .clickable { checked[idx] = !isChecked }
                        .padding(16.dp)
                ) {
                    Text(items[idx])
                }
            }
        }
        Button(onClick = onNext, modifier = Modifier.fillMaxWidth()) {
            Text("Дальше")
        }
    }
}

@Composable
fun FeelNoticeScreen(onDone: () -> Unit) {
    val options = listOf("температуру", "давление", "напряжение", "контакт одежды", "дыхание", "ничего")
    var selected by remember { mutableStateOf<Int?>(null) }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("Сегодня что легче заметить?", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            options.forEachIndexed { idx, label ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .selectable(
                            selected = selected == idx,
                            onClick = { selected = idx }
                        )
                        .padding(vertical = 8.dp)
                ) {
                    RadioButton(
                        selected = selected == idx,
                        onClick = null // клик теперь только на Row
                    )
                    Text(label)
                }
            }
        }
        Button(
            onClick = onDone,
            enabled = selected != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Дальше")
        }
    }
}

@Composable
fun FeelDoneScreen(onClose: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Хорошо.", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        Text("Ты сейчас здесь, в своём теле, в этой минуте.")
        Spacer(Modifier.height(24.dp))
        Button(onClick = onClose) { Text("Закрыть") }
    }
}
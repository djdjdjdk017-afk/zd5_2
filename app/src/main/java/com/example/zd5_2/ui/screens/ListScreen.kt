package com.example.zd5_2.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.zd5_2.data.Repository

private val CustomDarkColorScheme = darkColorScheme(
    background = Color(0xFF0D1B2A),
    surface = Color(0xFF1B263B),
    onBackground = Color.White,
    onSurface = Color.White,
    primaryContainer = Color(0xFF1B263B),
    onPrimaryContainer = Color.White
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(navController: NavHostController) {
    var isDarkTheme by rememberSaveable { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = if (isDarkTheme) CustomDarkColorScheme else lightColorScheme()
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = "Продуктовый магазин",
                            fontStyle = if (isDarkTheme) FontStyle.Italic else FontStyle.Normal
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                )
            },
            bottomBar = {
                BottomAppBar(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ) {
                    IconButton(onClick = { isDarkTheme = !isDarkTheme }) {
                        Icon(
                            imageVector = if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = "Сменить тему",
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(Repository.products) { product ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                navController.navigate("detail/${product.id}")
                            },
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = product.name,
                                style = MaterialTheme.typography.titleLarge,
                                fontStyle = if (isDarkTheme) FontStyle.Italic else FontStyle.Normal
                            )
                            Text(
                                text = "Цена: ${product.price} ₽",
                                style = MaterialTheme.typography.bodyMedium,
                                fontStyle = if (isDarkTheme) FontStyle.Italic else FontStyle.Normal
                            )
                            Text(
                                text = "Вес: ${product.weight}",
                                style = MaterialTheme.typography.bodySmall,
                                fontStyle = if (isDarkTheme) FontStyle.Italic else FontStyle.Normal
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, name = "Главный экран")
@Composable
fun ListScreenPreview() {
    MaterialTheme {
        Card {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Пример продукта", style = MaterialTheme.typography.titleLarge)
                Text("Цена: 100 ₽")
            }
        }
    }
}
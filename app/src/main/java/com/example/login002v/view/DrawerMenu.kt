package com.example.login002v.view

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chair
import androidx.compose.material.icons.filled.DesktopMac
import androidx.compose.material.icons.filled.DeveloperBoard
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Games
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LunchDining
import androidx.compose.material.icons.filled.Mouse
import androidx.compose.material.icons.filled.SettingsAccessibility
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VideogameAsset
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable

fun DrawerMenu(
    username: String,
    navController: NavController
) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Encabezado
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(MaterialTheme.colorScheme.primary)
        ) {
            Text(
                text = "Categorías :",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)
            )
        }

        // Lista de categorías
        LazyColumn(modifier = Modifier.weight(1f)) {
            item {
                NavigationDrawerItem(
                    label = { Text("Juegos de Mesa") },
                    selected = false,
                    onClick = {
                        val nombre = Uri.encode("Catan")
                        val precio = "29990"
                        navController.navigate("ProductoFormScreen/$nombre/$precio")
                    },
                    icon = { Icon(Icons.Default.DeveloperBoard, contentDescription = "Juegos") }
                )
            }

            item {
                NavigationDrawerItem(
                    label = { Text("Accesorios") },
                    selected = false,
                    onClick = {
                        val nombre = Uri.encode("Control Inalámbrico Xbox Series X")
                        val precio = "59990"
                        navController.navigate("ProductoFormScreen/$nombre/$precio")
                    },
                    icon = { Icon(Icons.Default.VideogameAsset, contentDescription = "Accesorios") }
                )
            }

            item {
                NavigationDrawerItem(
                    label = { Text("Consolas") },
                    selected = false,
                    onClick = {
                        val nombre = Uri.encode("PlayStation 5")
                        val precio = "549990"
                        navController.navigate("ProductoFormScreen/$nombre/$precio")
                    },
                    icon = { Icon(Icons.Default.Games, contentDescription = "Consolas") }
                )
            }

            item {
                NavigationDrawerItem(
                    label = { Text("Computadores Gamers") },
                    selected = false,
                    onClick = {
                        val nombre = Uri.encode("PC Gamer ASUS ROG Strix")
                        val precio = "1249990"
                        navController.navigate("ProductoFormScreen/$nombre/$precio")
                    },
                    icon = { Icon(Icons.Default.DesktopMac, contentDescription = "PC Gamer") }
                )
            }

            item {
                NavigationDrawerItem(
                    label = { Text("Sillas Gamers") },
                    selected = false,
                    onClick = {
                        val nombre = Uri.encode("Silla Gamer Secretlab Titan")
                        val precio = "349990"
                        navController.navigate("ProductoFormScreen/$nombre/$precio")
                    },
                    icon = { Icon(Icons.Default.Chair, contentDescription = "Sillas") }
                )
            }

            item {
                NavigationDrawerItem(
                    label = { Text("Mousepad") },
                    selected = false,
                    onClick = {
                        val nombre = Uri.encode("Mousepad Gamer Logitech G502 HERO")
                        val precio = "19990"
                        navController.navigate("ProductoFormScreen/$nombre/$precio")
                    },
                    icon = { Icon(Icons.Default.Mouse, contentDescription = "Mousepad") }
                )
            }

            item {
                NavigationDrawerItem(
                    label = { Text("Poleras Personalizadas") },
                    selected = false,
                    onClick = {
                        val nombre = Uri.encode("Polera Marvel Ropa Golathicus 'Level-Up'")
                        val precio = "14990"
                        navController.navigate("ProductoFormScreen/$nombre/$precio")
                    },
                    icon = { Icon(Icons.Default.SettingsAccessibility, contentDescription = "Poleras") }
                )
            }
        }

        // Footer
        Text(
            text = "@ 2025 Gamer Store",
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DrawerMenuPreview() {
    val navController = androidx.navigation.compose.rememberNavController()
    DrawerMenu(username = "Usuario Prueba", navController = navController)
}



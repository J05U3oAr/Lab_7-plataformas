package com.example.lab_7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                NotificationCenterScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun NotificationCenterScreen() {
    // Estado para recordar todas las notificaciones generadas
    val allNotifications = remember { NotificationSource.generateFakeNotifications() }

    // Estado para el filtro seleccionado (inicialmente muestra todas)
    var currentFilter: FilterType? by remember { mutableStateOf(null) }

    // Lista filtrada basada en la selección actual
    val displayedNotifications = remember(currentFilter, allNotifications) {
        if (currentFilter == null) allNotifications
        else applyNotificationFilter(allNotifications, currentFilter!!)
    }

    // Estructura principal de la pantalla
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F9F5))
    ) {
        // Barra superior con navegación
        TopNavigationBar()

        // Contenido principal con padding
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Column {
                // Título de la sección de filtros
                Text(
                    text = "Tipos de notificaciones",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF2E2E2E)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Sección de botones de filtro
                FilterButtonsRow(
                    selectedFilter = currentFilter,
                    onFilterChange = { newFilter ->
                        currentFilter = if (currentFilter == newFilter) null else newFilter
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Contenedor de notificaciones con scroll
                NotificationListContainer(
                    modifier = Modifier.fillMaxWidth(),
                    containerHeight = 420,
                    notifications = displayedNotifications
                )
            }
        }
    }
}

@Composable
private fun TopNavigationBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF2E7D32))
            .height(56.dp)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Botón de retroceso
        IconButton(
            onClick = { /* Acción de navegación hacia atrás */ }
        ) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Regresar",
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        // Título de la pantalla
        Text(
            text = "Notificaciones",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun FilterButtonsRow(
    selectedFilter: FilterType?,
    onFilterChange: (FilterType) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Filtro para notificaciones informativas
        FilterChip(
            selected = selectedFilter == FilterType.Informative,
            onClick = { onFilterChange(FilterType.Informative) },
            label = {
                Text(
                    "Informativas",
                    fontWeight = if (selectedFilter == FilterType.Informative) FontWeight.Bold else FontWeight.Normal
                )
            },
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = MaterialTheme.colorScheme.primary,
                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
            )
        )

        // Filtro para notificaciones de capacitación
        FilterChip(
            selected = selectedFilter == FilterType.Training,
            onClick = { onFilterChange(FilterType.Training) },
            label = {
                Text(
                    "Capacitaciones",
                    fontWeight = if (selectedFilter == FilterType.Training) FontWeight.Bold else FontWeight.Normal
                )
            },
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = MaterialTheme.colorScheme.tertiary,
                selectedLabelColor = MaterialTheme.colorScheme.onTertiary
            )
        )
    }
}
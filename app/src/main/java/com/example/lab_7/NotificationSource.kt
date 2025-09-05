package com.example.lab_7

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Enumeraciones para tipos de notificaciones y filtros
enum class NotificationCategory { Informative, Training }
enum class FilterType { ShowAll, Informative, Training }

// Data class para las notificaciones
data class NotificationData(
    val notificationId: String,
    val headline: String,
    val content: String,
    val category: NotificationCategory,
    val timeStamp: String
)

// Función para filtrar notificaciones según el tipo seleccionado
fun applyNotificationFilter(
    notificationList: List<NotificationData>,
    selectedFilter: FilterType
): List<NotificationData> = when (selectedFilter) {
    FilterType.ShowAll -> notificationList
    FilterType.Informative -> notificationList.filter { it.category == NotificationCategory.Informative }
    FilterType.Training -> notificationList.filter { it.category == NotificationCategory.Training }
}

// Objeto que genera las notificaciones falsas
object NotificationSource {
    fun generateFakeNotifications(): List<NotificationData> {
        val informativeMessages = listOf(
            Pair("Actualización disponible", "Nueva versión 2.1.0 disponible. Descárgala desde Google Play Store."),
            Pair("Sistema actualizado", "Tu dispositivo ha recibido una actualización de seguridad importante."),
            Pair("Backup recomendado", "Realiza una copia de seguridad de tus archivos importantes."),
            Pair("Nueva característica", "Descubre las funciones recientemente añadidas a la aplicación."),
            Pair("Mantenimiento del servidor", "Servicio no disponible el viernes de 1:00-3:00 AM."),
            Pair("Términos actualizados", "Revisa los nuevos términos y condiciones de uso."),
            Pair("Personalización mejorada", "Más opciones de personalización disponibles en tu perfil."),
            Pair("Mejoras de seguridad", "Implementamos protocolos de seguridad adicionales."),
            Pair("Cambio de contraseña", "Te recomendamos actualizar tu contraseña regularmente."),
            Pair("Nuevas integraciones", "Conecta con servicios adicionales desde la app."),
            Pair("Rendimiento optimizado", "La aplicación ahora es más rápida y eficiente."),
            Pair("Configuración ampliada", "Nuevas opciones de configuración disponibles."),
            Pair("Parche crítico", "Actualización importante que soluciona vulnerabilidades."),
            Pair("Interfaz renovada", "Experiencia de usuario mejorada con nuevo diseño."),
            Pair("Guía actualizada", "Nueva documentación de ayuda disponible."),
            Pair("Licencia por vencer", "Tu suscripción premium expira en 15 días."),
            Pair("API mejorada", "Nuevas funcionalidades para desarrolladores en API v3.0."),
            Pair("Correcciones menores", "Bugs solucionados y estabilidad mejorada."),
            Pair("Idiomas añadidos", "Soporte para idiomas adicionales implementado."),
            Pair("Uso de datos", "Revisa tu consumo de datos del mes actual."),
            Pair("Compatibilidad extendida", "Soporte para dispositivos adicionales."),
            Pair("Auto-actualización", "Las actualizaciones automáticas están habilitadas."),
            Pair("Navegación mejorada", "Nuevo sistema de navegación más intuitivo."),
            Pair("Configuración de privacidad", "Actualiza tus preferencias de privacidad."),
            Pair("Sincronización activa", "Todos tus datos se sincronizan automáticamente.")
        )

        val trainingMessages = listOf(
            Pair("Capacitación programada", "Sesión de entrenamiento el lunes 25 de agosto a las 2:00 PM en INTECAP."),
            Pair("Recordatorio: Taller mañana", "No olvides el taller de 4:00 PM en las instalaciones del centro."),
            Pair("Curso de desarrollo", "Nuevo curso de programación Android con Kotlin disponible."),
            Pair("Taller de UX/UI", "Aprende principios de diseño de interfaces de usuario."),
            Pair("Conferencia tecnológica", "Evento sobre inteligencia artificial y machine learning."),
            Pair("Entrenamiento obligatorio", "Capacitación en ciberseguridad para todo el personal."),
            Pair("Seminario de eficiencia", "Técnicas de productividad y gestión del tiempo."),
            Pair("Curso de gestión", "Desarrolla competencias de liderazgo y management."),
            Pair("Workshop técnico", "Entrenamiento en herramientas de desarrollo modernas."),
            Pair("Seminario de innovación", "Metodologías ágiles y pensamiento disruptivo."),
            Pair("Taller de soft skills", "Habilidades de comunicación y trabajo en equipo."),
            Pair("Curso de data science", "Análisis de datos y estadística aplicada."),
            Pair("Metodologías ágiles", "Scrum Master y Product Owner certification."),
            Pair("Workshop de creatividad", "Técnicas de brainstorming y design thinking."),
            Pair("Marketing digital", "Estrategias de posicionamiento online y SEO."),
            Pair("Gestión de proyectos", "PMP certification y metodologías PMI."),
            Pair("Curso de IA", "Fundamentos de inteligencia artificial y deep learning."),
            Pair("Taller de ventas", "Técnicas de negociación y cierre de ventas."),
            Pair("Blockchain workshop", "Criptomonedas y tecnología distribuida."),
            Pair("Diseño gráfico", "Adobe Creative Suite y principios de diseño."),
            Pair("Testing automatizado", "QA y testing de aplicaciones móviles."),
            Pair("Presentaciones efectivas", "Storytelling y técnicas de presentación."),
            Pair("DevOps training", "CI/CD, Docker y automatización de despliegues."),
            Pair("Base de datos", "SQL avanzado y optimización de consultas."),
            Pair("Cloud computing", "AWS, Azure y Google Cloud Platform.")
        )

        val timeStamps = listOf(
            "hace 5 min", "hace 15 min", "hace 1 hora", "hace 2 horas", "hace 3 horas",
            "ayer", "hace 2 días", "hace 3 días", "hace 1 semana", "hace 2 semanas"
        )

        return (0 until 50).map { index ->
            val isInformative = index % 2 == 0
            val messageList = if (isInformative) informativeMessages else trainingMessages
            val selectedMessage = messageList[index / 2 % messageList.size]

            NotificationData(
                notificationId = "notif_$index",
                headline = selectedMessage.first,
                content = selectedMessage.second,
                category = if (isInformative) NotificationCategory.Informative else NotificationCategory.Training,
                timeStamp = timeStamps[index % timeStamps.size]
            )
        }
    }
}

// Colores personalizados para el tema
private val BackgroundColor = Color(0xFFF0F8FF)
private val InformativeIconBg = Color(0xFFE3F2FD)
private val TrainingIconBg = Color(0xFFFFF3E0)
private val TextPrimary = Color(0xFF1A1A1A)
private val TextSecondary = Color(0xFF424242)

// Función para obtener especificaciones de iconos según el tipo
@Composable
private fun getIconSpecs(category: NotificationCategory): Triple<Color, ImageVector, Color> = when (category) {
    NotificationCategory.Informative -> Triple(
        InformativeIconBg,
        Icons.Default.Info,
        MaterialTheme.colorScheme.primary
    )
    NotificationCategory.Training -> Triple(
        TrainingIconBg,
        Icons.Default.Person,
        MaterialTheme.colorScheme.tertiary
    )
}

// Composable para mostrar una notificación individual
@Composable
private fun NotificationItemCard(notification: NotificationData) {
    val (iconBg, iconVector, iconColor) = getIconSpecs(notification.category)

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = BackgroundColor
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Ícono de la notificación
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = iconVector,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Contenido de texto
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = notification.headline,
                    color = TextPrimary,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = notification.content,
                    color = TextSecondary,
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 20.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = notification.timeStamp,
                    color = TextSecondary.copy(alpha = 0.7f),
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}

// Contenedor principal de las notificaciones con scroll
@Composable
fun NotificationListContainer(
    modifier: Modifier = Modifier,
    containerHeight: Int = 450,
    notifications: List<NotificationData> = NotificationSource.generateFakeNotifications()
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(containerHeight.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFAFDFF)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(notifications, key = { it.notificationId }) { notification ->
                NotificationItemCard(notification)
            }
        }
    }
}
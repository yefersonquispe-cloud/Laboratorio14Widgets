package com.yeferson.laboratorio14widgets

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val Fondo = Color(0xFFF5F6FA)
val Oscuro = Color(0xFF1C1C1E)
val Naranja = Color(0xFFFF7A1A)

data class Ia(
    val id: String,
    val nombre: String,
    val empresa: String,
    val imagen: Int,
    val color: Color,
    val nivel: Float,
    val idealPara: String,
    val descripcion: String,
    val fortalezas: List<String>,
    val debilidades: List<String>
)

val listaIas = listOf(
    Ia(
        "chatgpt", "ChatGPT", "OpenAI", R.drawable.ic_chatgpt, Color(0xFF10A37F), 0.9f,
        "Aprender y resolver dudas",
        "IA líder en programación, razonamiento y resolución de problemas complejos.",
        listOf(
            "Excelente para programar y depurar código.",
            "Explica conceptos de forma clara.",
            "Soporta muchos lenguajes y tecnologías."
        ),
        listOf(
            "Puede inventar funciones o librerías que no existen.",
            "Sus respuestas a veces son muy largas."
        )
    ),
    Ia(
        "claude", "Claude", "Anthropic", R.drawable.ic_claude, Color(0xFFD97757), 0.95f,
        "Proyectos grandes y código limpio",
        "IA destacada en escritura de código limpio y en el análisis de proyectos grandes.",
        listOf(
            "Maneja contextos muy largos y proyectos completos.",
            "Genera código ordenado y bien estructurado.",
            "Muy bueno refactorizando y revisando código."
        ),
        listOf(
            "Puede ser demasiado cauteloso en algunas respuestas.",
            "Límites de uso en su versión gratuita."
        )
    ),
    Ia(
        "gemini", "Gemini", "Google", R.drawable.ic_gemini, Color(0xFF4285F4), 0.85f,
        "Android y ecosistema Google",
        "IA de Google integrada con su ecosistema y con búsqueda de información actual.",
        listOf(
            "Integración con Android Studio y Google.",
            "Acceso a información actualizada.",
            "Rápido para generar ejemplos sencillos."
        ),
        listOf(
            "Menos preciso en problemas de lógica complejos.",
            "A veces da respuestas poco detalladas."
        )
    )
)

class DetalleActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.light(0, 0))
        val ia = listaIas.find { it.id == intent.getStringExtra("ia") } ?: listaIas[0]
        setContent {
            DetalleScreen(ia) { finish() }
        }
    }
}

@Composable
fun DetalleScreen(ia: Ia, onVolver: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fondo)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconoIa(ia, 80)
            Column(modifier = Modifier.padding(start = 16.dp)) {
                Text(ia.nombre, color = Oscuro, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                Text("(${ia.empresa})", color = Color.Gray, fontSize = 18.sp)
            }
        }
        Text(
            ia.descripcion,
            color = Color.DarkGray,
            fontSize = 16.sp,
            modifier = Modifier.padding(vertical = 16.dp)
        )
        Text(
            "⭐ Ideal para: ${ia.idealPara}",
            color = ia.color,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(ia.color.copy(alpha = 0.12f))
                .padding(horizontal = 14.dp, vertical = 8.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text("Nivel para programar: ${(ia.nivel * 100).toInt()}%", color = Oscuro, fontSize = 15.sp)
        LinearProgressIndicator(
            progress = { ia.nivel },
            color = ia.color,
            trackColor = ia.color.copy(alpha = 0.2f),
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 20.dp).height(8.dp)
        )
        Seccion("Fortalezas", "✓", ia.fortalezas, ia.color)
        Spacer(modifier = Modifier.height(16.dp))
        Seccion("Debilidades", "✗", ia.debilidades, Color(0xFFE53935))
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onVolver,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Oscuro)
        ) {
            Text("Volver", color = Color.White, fontSize = 17.sp)
        }
    }
}

@Composable
fun IconoIa(ia: Ia, tamano: Int) {
    Image(
        painter = painterResource(ia.imagen),
        contentDescription = ia.nombre,
        modifier = Modifier.size(tamano.dp)
    )
}

@Composable
fun Seccion(titulo: String, marca: String, items: List<String>, color: Color) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(16.dp))
            .border(1.dp, color.copy(alpha = 0.4f), RoundedCornerShape(16.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("</> $titulo", color = color, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        items.forEach {
            Text("$marca  $it", color = Oscuro, fontSize = 15.sp)
        }
    }
}

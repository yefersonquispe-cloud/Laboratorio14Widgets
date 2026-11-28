package com.yeferson.laboratorio14widgets

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.light(0, 0))
        setContent {
            InicioScreen(onSalir = { finishAffinity() }) { ia ->
                startActivity(Intent(this, DetalleActivity::class.java).putExtra("ia", ia.id))
            }
        }
    }
}

@Composable
fun InicioScreen(onSalir: () -> Unit, onSeleccionar: (Ia) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fondo)
            .safeDrawingPadding()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "</>  IA Dev",
            color = Naranja,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(Naranja.copy(alpha = 0.12f))
                .padding(horizontal = 16.dp, vertical = 6.dp)
        )
        Text(
            buildAnnotatedString {
                append("¿Cuál es la mejor IA para ")
                withStyle(SpanStyle(color = Naranja)) { append("programar?") }
            },
            color = Oscuro,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Text(
            "Compara las 3 IA más potentes para desarrollo de software y elige la que mejor se adapte a tu flujo de trabajo.",
            color = Color.Gray,
            fontSize = 15.sp,
            textAlign = TextAlign.Center
        )
        listaIas.forEach { ia ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color.White)
                    .border(1.dp, ia.color.copy(alpha = 0.5f), RoundedCornerShape(18.dp))
                    .clickable { onSeleccionar(ia) }
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconoIa(ia, 56)
                Column(modifier = Modifier.weight(1f).padding(start = 16.dp)) {
                    Text(ia.nombre, color = Oscuro, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("(${ia.empresa})", color = Color.Gray, fontSize = 15.sp)
                }
                Text("›", color = ia.color, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            }
        }
        Button(
            onClick = onSalir,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Oscuro)
        ) {
            Text("Salir", color = Color.White, fontSize = 17.sp)
        }
    }
}

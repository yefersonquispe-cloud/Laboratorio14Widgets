package com.yeferson.laboratorio14widgets

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.action.ActionParameters
import androidx.glance.action.actionParametersOf
import androidx.glance.action.actionStartActivity
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.RowScope
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider

val IA_KEY = ActionParameters.Key<String>("ia")

class SimpleWidgetContent : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            GlanceTheme {
                MyContent()
            }
        }
    }

    @Composable
    private fun MyContent() {
        Column(
            modifier = GlanceModifier.fillMaxSize()
                .background(ColorProvider(Color(0xFFFFFFFF)))
                .cornerRadius(24.dp)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = GlanceModifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "</>",
                    modifier = GlanceModifier.padding(end = 8.dp),
                    style = TextStyle(
                        color = ColorProvider(Color(0xFFFF7A1A)),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Column {
                    Text(
                        text = "¿Cuál es la mejor IA para programar?",
                        style = TextStyle(
                            color = ColorProvider(Color(0xFF1C1C1E)),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Text(
                        text = "Toca una IA para ver sus fortalezas",
                        style = TextStyle(
                            color = ColorProvider(Color(0xFF6E6E73)),
                            fontSize = 12.sp
                        )
                    )
                }
            }

            Spacer(modifier = GlanceModifier.height(8.dp))
            Row(
                modifier = GlanceModifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IaItem("ChatGPT", R.drawable.ic_chatgpt, "chatgpt")
                IaItem("Claude", R.drawable.ic_claude, "claude")
                IaItem("Gemini", R.drawable.ic_gemini, "gemini")
            }
            Spacer(modifier = GlanceModifier.height(8.dp))
            Box(
                modifier = GlanceModifier
                    .background(ColorProvider(Color(0xFFFFF1E6)))
                    .cornerRadius(12.dp)
                    .padding(horizontal = 14.dp, vertical = 6.dp)
                    .clickable(actionStartActivity<MainActivity>()),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Compara y elige la ideal para ti ›",
                    style = TextStyle(
                        color = ColorProvider(Color(0xFFFF7A1A)),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}

@Composable
private fun RowScope.IaItem(nombre: String, imagen: Int, id: String) {
    Column(
        modifier = GlanceModifier.defaultWeight()
            .clickable(actionStartActivity<DetalleActivity>(actionParametersOf(IA_KEY to id))),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            provider = ImageProvider(imagen),
            contentDescription = nombre,
            modifier = GlanceModifier.size(56.dp)
        )
        Text(
            text = nombre,
            style = TextStyle(
                color = ColorProvider(Color(0xFF1C1C1E)),
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
        )
    }
}

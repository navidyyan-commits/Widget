package com.example.mlbbranktracker

import android.content.Context
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.defaultWeight
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.glance.Color

class RankWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            Column(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .background(ColorProvider(Color(0xFFF1F2F5)))
                    .padding(14.dp),
                verticalAlignment = Alignment.Vertical.CenterVertically
            ) {
                Row(
                    modifier = GlanceModifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Vertical.CenterVertically
                ) {
                    Text(
                        "MLBB RANK",
                        style = TextStyle(
                            color = ColorProvider(Color(0xFF343844)),
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Spacer(GlanceModifier.defaultWeight())
                    Text(
                        "SYNC —",
                        style = TextStyle(color = ColorProvider(Color(0xFF737987)))
                    )
                }

                Spacer(GlanceModifier.height(8.dp))

                Row(
                    modifier = GlanceModifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Vertical.CenterVertically
                ) {
                    Column(modifier = GlanceModifier.defaultWeight()) {
                        Text(
                            "YOUR RANK",
                            style = TextStyle(color = ColorProvider(Color(0xFF737987)))
                        )
                        Text(
                            "Belum tersambung",
                            style = TextStyle(
                                color = ColorProvider(Color(0xFF242832)),
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                    Text(
                        "— ★",
                        style = TextStyle(
                            color = ColorProvider(Color(0xFF343844)),
                            fontWeight = FontWeight.Bold
                        )
                    )
                }

                Spacer(GlanceModifier.height(8.dp))

                Row(modifier = GlanceModifier.fillMaxWidth()) {
                    Column(modifier = GlanceModifier.defaultWeight()) {
                        Text("WIN RATE", style = TextStyle(color = ColorProvider(Color(0xFF737987))))
                        Text("—%", style = TextStyle(color = ColorProvider(Color(0xFF242832)), fontWeight = FontWeight.Bold))
                    }
                    Column(modifier = GlanceModifier.defaultWeight()) {
                        Text("MATCH", style = TextStyle(color = ColorProvider(Color(0xFF737987))))
                        Text("—", style = TextStyle(color = ColorProvider(Color(0xFF242832)), fontWeight = FontWeight.Bold))
                    }
                    Column(modifier = GlanceModifier.defaultWeight()) {
                        Text("HERO", style = TextStyle(color = ColorProvider(Color(0xFF737987))))
                        Text("—", style = TextStyle(color = ColorProvider(Color(0xFF242832)), fontWeight = FontWeight.Bold))
                    }
                }
            }
        }
    }
}

class RankWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = RankWidget()
}

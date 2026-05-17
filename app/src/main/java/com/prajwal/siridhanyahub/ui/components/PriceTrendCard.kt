package com.prajwal.siridhanyahub.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prajwal.siridhanyahub.ui.theme.CardBackground
import com.prajwal.siridhanyahub.ui.theme.PrimaryGreen
import com.prajwal.siridhanyahub.ui.theme.PrimaryText

@Composable
fun PriceTrendCard() {

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(30.dp),

        colors = CardDefaults.cardColors(
            containerColor = CardBackground
        )
    ) {

        Column(
            modifier = Modifier.padding(24.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                Column {

                    Text(
                        text = "Foxtail Millet",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryText
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Weekly Price Trend",
                        color = PrimaryText.copy(alpha = 0.7f)
                    )
                }

                Row {

                    Icon(
                        imageVector =
                            Icons.Default.TrendingUp,

                        contentDescription = null,

                        tint = PrimaryGreen
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = "+12%",
                        color = PrimaryGreen,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            ) {

                val points = listOf(
                    Offset(0f, 160f),
                    Offset(120f, 120f),
                    Offset(240f, 140f),
                    Offset(360f, 80f),
                    Offset(480f, 40f)
                )

                for (i in 0 until points.size - 1) {

                    drawLine(
                        color = PrimaryGreen,

                        start = points[i],

                        end = points[i + 1],

                        strokeWidth = 10f,

                        cap = StrokeCap.Round
                    )
                }
            }
        }
    }
}
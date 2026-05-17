package com.prajwal.siridhanyahub.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileStatCard(
    title: String,
    value: String,
    gradient: List<Color>
) {

    Card(
        modifier = Modifier
            .width(170.dp)
            .height(120.dp),

        shape = RoundedCornerShape(28.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.linearGradient(
                        colors = gradient
                    )
                )
                .padding(20.dp)
        ) {

            Column(
                modifier = Modifier.fillMaxSize(),

                verticalArrangement =
                    Arrangement.SpaceBetween
            ) {

                Text(
                    text = title,
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 15.sp
                )

                Text(
                    text = value,
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}
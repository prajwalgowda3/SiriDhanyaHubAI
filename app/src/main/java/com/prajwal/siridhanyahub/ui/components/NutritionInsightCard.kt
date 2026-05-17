package com.prajwal.siridhanyahub.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MonitorHeart
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prajwal.siridhanyahub.ui.theme.CardBackground
import com.prajwal.siridhanyahub.ui.theme.PrimaryGreen
import com.prajwal.siridhanyahub.ui.theme.PrimaryText

@Composable
fun NutritionInsightCard() {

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

            Text(
                text = "Daily Nutrition Insights",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(24.dp))

            NutritionRow(
                icon = {
                    Icon(
                        imageVector =
                            Icons.Default.Restaurant,
                        contentDescription = null,
                        tint = PrimaryGreen
                    )
                },

                title = "Protein Rich",

                value = "Ragi supports muscle growth."
            )

            Spacer(modifier = Modifier.height(18.dp))

            NutritionRow(
                icon = {
                    Icon(
                        imageVector =
                            Icons.Default.LocalFireDepartment,
                        contentDescription = null,
                        tint = Color(0xFFE65100)
                    )
                },

                title = "Energy Boost",

                value = "Foxtail millet improves stamina."
            )

            Spacer(modifier = Modifier.height(18.dp))

            NutritionRow(
                icon = {
                    Icon(
                        imageVector =
                            Icons.Default.MonitorHeart,
                        contentDescription = null,
                        tint = Color.Red
                    )
                },

                title = "Heart Health",

                value = "Millets support healthy cholesterol."
            )
        }
    }
}

@Composable
fun NutritionRow(
    icon: @Composable () -> Unit,
    title: String,
    value: String
) {

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(54.dp)
                .background(
                    Color.White,
                    shape = RoundedCornerShape(18.dp)
                ),

            contentAlignment = Alignment.Center
        ) {

            icon()
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column {

            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = value,
                fontSize = 14.sp,
                color = PrimaryText.copy(alpha = 0.7f)
            )
        }
    }
}
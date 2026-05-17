package com.prajwal.siridhanyahub.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prajwal.siridhanyahub.ui.theme.CardBackground
import com.prajwal.siridhanyahub.ui.theme.PrimaryText

@Composable
fun PremiumRecipeCard(
    title: String,
    subtitle: String,
    image: Int
) {

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(28.dp),

        colors = CardDefaults.cardColors(
            containerColor = CardBackground
        )
    ) {

        Column {

            Image(
                painter = painterResource(image),
                contentDescription = title,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),

                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Row(
                    horizontalArrangement =
                        Arrangement.spacedBy(10.dp)
                ) {

                    RecipeInfoChip(
                        text = "High Protein",
                        color = Color(0xFF2E7D32)
                    )

                    RecipeInfoChip(
                        text = "25 mins",
                        color = Color(0xFFE0913D)
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = subtitle,
                    fontSize = 15.sp,
                    color = PrimaryText.copy(alpha = 0.7f)
                )
            }
        }
    }
}
package com.prajwal.siridhanyahub.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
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
import com.prajwal.siridhanyahub.ui.theme.PrimaryText

@Composable
fun AchievementCard(
    title: String,
    subtitle: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                CardBackground,
                shape = RoundedCornerShape(24.dp)
            )
            .padding(20.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(60.dp)
                .background(
                    Color(0xFFFFF3E0),
                    shape = RoundedCornerShape(20.dp)
                ),

            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector =
                    Icons.Default.EmojiEvents,

                contentDescription = null,

                tint = Color(0xFFE0913D),

                modifier = Modifier.size(32.dp)
            )
        }

        Spacer(modifier = Modifier.width(18.dp))

        Column {

            Text(
                text = title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = subtitle,
                fontSize = 14.sp,
                color = PrimaryText.copy(alpha = 0.7f)
            )
        }
    }
}
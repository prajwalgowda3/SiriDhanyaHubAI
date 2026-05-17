package com.prajwal.siridhanyahub.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun TypingIndicator() {

    Box(
        modifier = Modifier
            .background(
                Color.White,
                shape = RoundedCornerShape(24.dp)
            )
            .padding(
                horizontal = 18.dp,
                vertical = 14.dp
            )
    ) {

        Row(
            horizontalArrangement =
                Arrangement.spacedBy(8.dp)
        ) {

            repeat(3) {

                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .background(
                            Color.Gray,
                            shape = CircleShape
                        )
                )
            }
        }
    }
}
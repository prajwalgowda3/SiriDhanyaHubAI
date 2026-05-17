package com.prajwal.siridhanyahub.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SuggestionChip(
    text: String,
    onClick: () -> Unit
) {

    androidx.compose.foundation.layout.Box(
        modifier = Modifier
            .background(
                color = Color.White,
                shape = RoundedCornerShape(18.dp)
            )
            .clickable {

                onClick()
            }
            .padding(
                horizontal = 18.dp,
                vertical = 12.dp
            )
    ) {

        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Black
        )
    }
}
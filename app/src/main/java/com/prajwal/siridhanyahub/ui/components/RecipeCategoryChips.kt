package com.prajwal.siridhanyahub.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prajwal.siridhanyahub.ui.theme.PrimaryGreen

@Composable
fun RecipeCategoryChips() {

    val categories = listOf(
        "Breakfast",
        "Protein Rich",
        "Diabetic Friendly",
        "Traditional",
        "Weight Loss"
    )

    var selected by remember {
        mutableStateOf("Breakfast")
    }

    LazyRow(
        horizontalArrangement =
            Arrangement.spacedBy(12.dp)
    ) {

        items(categories) { category ->

            val isSelected =
                selected == category

            Box(
                modifier = Modifier
                    .background(

                        color =

                            if (isSelected)
                                PrimaryGreen
                            else
                                Color.White,

                        shape = RoundedCornerShape(18.dp)
                    )
                    .clickable {

                        selected = category
                    }
                    .padding(
                        horizontal = 22.dp,
                        vertical = 12.dp
                    ),

                contentAlignment =
                    Alignment.Center
            ) {

                Text(
                    text = category,

                    color =

                        if (isSelected)
                            Color.White
                        else
                            Color.Black,

                    fontWeight = FontWeight.SemiBold,

                    fontSize = 15.sp
                )
            }
        }
    }
}
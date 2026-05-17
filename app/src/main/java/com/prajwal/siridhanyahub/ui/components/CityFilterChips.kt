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
fun CityFilterChips() {

    val cities = listOf(
        "Bengaluru",
        "Mysuru",
        "Hubli",
        "Tumakuru",
        "Mangaluru"
    )

    var selectedCity by remember {
        mutableStateOf("Bengaluru")
    }

    LazyRow(
        horizontalArrangement =
            Arrangement.spacedBy(12.dp)
    ) {

        items(cities) { city ->

            val isSelected =
                city == selectedCity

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

                        selectedCity = city
                    }
                    .padding(
                        horizontal = 20.dp,
                        vertical = 12.dp
                    ),

                contentAlignment =
                    Alignment.Center
            ) {

                Text(
                    text = city,

                    color =

                        if (isSelected)
                            Color.White
                        else
                            Color.Black,

                    fontSize = 15.sp,

                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
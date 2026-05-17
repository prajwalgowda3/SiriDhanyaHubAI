package com.prajwal.siridhanyahub.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prajwal.siridhanyahub.ui.components.CityFilterChips
import com.prajwal.siridhanyahub.ui.components.MandiStatCard
import com.prajwal.siridhanyahub.ui.components.PriceTrendCard
import com.prajwal.siridhanyahub.ui.theme.CreamBackground
import com.prajwal.siridhanyahub.ui.theme.PrimaryText

@Composable
fun MandiScreen() {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
            .padding(20.dp)
    ) {

        // HEADER
        item {

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Mandi Watch",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Track millet market trends and live pricing insights.",
                fontSize = 16.sp,
                color = PrimaryText.copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.height(30.dp))
        }

        // FILTER CHIPS
        item {

            CityFilterChips()

            Spacer(modifier = Modifier.height(32.dp))
        }

        // ANALYTICS CARDS
        item {

            Text(
                text = "Market Analytics",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(18.dp))

            LazyRow(
                horizontalArrangement =
                    Arrangement.spacedBy(16.dp)
            ) {

                item {

                    MandiStatCard(
                        title = "Top Growth",
                        value = "+18%",
                        subtitle = "Foxtail Millet",
                        gradient = listOf(
                            Color(0xFF2E7D32),
                            Color(0xFF66BB6A)
                        )
                    )
                }

                item {

                    MandiStatCard(
                        title = "Highest Demand",
                        value = "Ragi",
                        subtitle = "Bengaluru",
                        gradient = listOf(
                            Color(0xFFE0913D),
                            Color(0xFFF2B366)
                        )
                    )
                }

                item {

                    MandiStatCard(
                        title = "Market Stability",
                        value = "92%",
                        subtitle = "Healthy market",
                        gradient = listOf(
                            Color(0xFF6A1B9A),
                            Color(0xFFAB47BC)
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }

        // PRICE TREND
        item {

            PriceTrendCard()

            Spacer(modifier = Modifier.height(32.dp))
        }

        // LIVE PRICES
        item {

            Text(
                text = "Today's Prices",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(18.dp))
        }

        items(
            listOf(
                Triple("Foxtail Millet", "₹95/kg", "+4%"),
                Triple("Ragi", "₹70/kg", "+2%"),
                Triple("Barnyard Millet", "₹88/kg", "-1%"),
                Triple("Little Millet", "₹82/kg", "+5%"),
                Triple("Kodo Millet", "₹91/kg", "+3%")
            )
        ) { item ->

            androidx.compose.material3.Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),

                    horizontalArrangement =
                        Arrangement.SpaceBetween
                ) {

                    Column {

                        Text(
                            text = item.first,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = item.second,
                            fontSize = 16.sp
                        )
                    }

                    Text(
                        text = item.third,
                        color =
                            if (item.third.contains("-"))
                                Color.Red
                            else
                                Color(0xFF2E7D32),

                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }
            }
        }

        item {

            Spacer(modifier = Modifier.height(60.dp))
        }
    }
}
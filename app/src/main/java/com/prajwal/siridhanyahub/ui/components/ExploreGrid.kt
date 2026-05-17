package com.prajwal.siridhanyahub.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ExploreItem(
    val title: String,
    val subtitle: String,
    val icon: @Composable () -> Unit,
    val gradient: List<Color>
)

@Composable
fun ExploreGrid(

    onMandiClick: () -> Unit,

    onRecipeClick: () -> Unit,

    onAiClick: () -> Unit,

    onBuyClick: () -> Unit
) {

    val items = listOf(

        ExploreItem(
            title = "Mandi Watch",
            subtitle = "Live prices",

            icon = {
                Icon(
                    imageVector =
                        Icons.Default.LocalFlorist,
                    contentDescription = null,
                    tint = Color.White
                )
            },

            gradient = listOf(
                Color(0xFF2E7D32),
                Color(0xFF66BB6A)
            )
        ),

        ExploreItem(
            title = "Recipe Lab",
            subtitle = "Healthy meals",

            icon = {
                Icon(
                    imageVector =
                        Icons.Default.MenuBook,
                    contentDescription = null,
                    tint = Color.White
                )
            },

            gradient = listOf(
                Color(0xFFE0913D),
                Color(0xFFF2B366)
            )
        ),

        ExploreItem(
            title = "AI Assistant",
            subtitle = "Smart guidance",

            icon = {
                Icon(
                    imageVector =
                        Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = Color.White
                )
            },

            gradient = listOf(
                Color(0xFF00695C),
                Color(0xFF26A69A)
            )
        ),

        ExploreItem(
            title = "Direct Buy",
            subtitle = "Shop millets",

            icon = {
                Icon(
                    imageVector =
                        Icons.Default.ShoppingCart,
                    contentDescription = null,
                    tint = Color.White
                )
            },

            gradient = listOf(
                Color(0xFF6A1B9A),
                Color(0xFFAB47BC)
            )
        )
    )

    Column {

        Text(
            text = "Explore",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(18.dp))

        LazyVerticalGrid(

            columns = GridCells.Fixed(2),

            horizontalArrangement =
                Arrangement.spacedBy(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(16.dp),

            modifier = Modifier.height(420.dp)
        ) {

            items(items.size) { index ->

                val item = items[index]

                val clickAction = when (index) {

                    0 -> onMandiClick

                    1 -> onRecipeClick

                    2 -> onAiClick

                    else -> onBuyClick
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(190.dp)
                        .clickable {

                            clickAction()
                        },

                    shape = RoundedCornerShape(30.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = Color.Transparent
                    )
                ) {

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                brush = Brush.linearGradient(
                                    colors = item.gradient
                                )
                            )
                            .padding(22.dp)
                    ) {

                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement =
                                Arrangement.SpaceBetween
                        ) {

                            Box(
                                modifier = Modifier
                                    .size(60.dp)
                                    .background(
                                        Color.White.copy(alpha = 0.2f),
                                        shape = RoundedCornerShape(20.dp)
                                    ),

                                contentAlignment = Alignment.Center
                            ) {

                                item.icon()
                            }

                            Column {

                                Text(
                                    text = item.title,
                                    color = Color.White,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(
                                    modifier = Modifier.height(6.dp)
                                )

                                Text(
                                    text = item.subtitle,
                                    color = Color.White.copy(alpha = 0.85f),
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
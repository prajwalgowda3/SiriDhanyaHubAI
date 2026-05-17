package com.prajwal.siridhanyahub.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.prajwal.siridhanyahub.data.model.Product
import com.prajwal.siridhanyahub.data.model.ProductData
import com.prajwal.siridhanyahub.ui.components.AiBanner
import com.prajwal.siridhanyahub.ui.components.DashboardHeader
import com.prajwal.siridhanyahub.ui.components.ExploreGrid
import com.prajwal.siridhanyahub.ui.components.LiveMarketCard
import com.prajwal.siridhanyahub.ui.components.NutritionInsightCard
import com.prajwal.siridhanyahub.ui.components.ProductCard
import com.prajwal.siridhanyahub.ui.components.QuickStatCard
import com.prajwal.siridhanyahub.ui.components.RecipeCarousel
import com.prajwal.siridhanyahub.ui.components.SearchBar
import com.prajwal.siridhanyahub.ui.components.SectionHeader
import com.prajwal.siridhanyahub.ui.theme.CreamBackground
import com.prajwal.siridhanyahub.ui.theme.PrimaryText

@Composable
fun HomeScreen(
    navController: NavController,
    onProductClick: (Product) -> Unit,
    onAiAssistantClick: () -> Unit
) {

    val searchQuery = remember {
        mutableStateOf("")
    }

    val products = ProductData.products

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
            .padding(20.dp)
    ) {

        // HEADER
        item {

            Spacer(modifier = Modifier.height(12.dp))

            DashboardHeader()

            Spacer(modifier = Modifier.height(28.dp))

            LiveMarketCard()

            Spacer(modifier = Modifier.height(28.dp))

            SearchBar(
                value = searchQuery,
                placeholder = "Search for millets..."
            )

            Spacer(modifier = Modifier.height(32.dp))
        }

        // LIVE INSIGHTS
        item {

            Text(
                text = "Live Insights",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(18.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                item {

                    QuickStatCard(
                        title = "Market Growth",
                        value = "+18%",
                        gradient = listOf(
                            Color(0xFF2E7D32),
                            Color(0xFF66BB6A)
                        )
                    )
                }

                item {

                    QuickStatCard(
                        title = "Healthy Recipes",
                        value = "120+",
                        gradient = listOf(
                            Color(0xFFE0913D),
                            Color(0xFFF2B366)
                        )
                    )
                }

                item {

                    QuickStatCard(
                        title = "Protein Rich",
                        value = "High",
                        gradient = listOf(
                            Color(0xFF6A1B9A),
                            Color(0xFFAB47BC)
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            RecipeCarousel()

            Spacer(modifier = Modifier.height(32.dp))

            AiBanner(
                onClick = {

                    onAiAssistantClick()
                }
            )

            Spacer(modifier = Modifier.height(32.dp))

            NutritionInsightCard()

            Spacer(modifier = Modifier.height(32.dp))

            ExploreGrid(

                onMandiClick = {

                },

                onRecipeClick = {

                },

                onAiClick = {

                    onAiAssistantClick()
                },

                onBuyClick = {

                }
            )

            Spacer(modifier = Modifier.height(32.dp))
        }

        // PRODUCTS SECTION
        item {

            SectionHeader(title = "Popular Millets")

            Spacer(modifier = Modifier.height(20.dp))

            LazyRow(
                horizontalArrangement =
                    Arrangement.spacedBy(16.dp)
            ) {

                items(products) { product ->

                    ProductCard(

                        product = product,

                        onProductClick = {

                            onProductClick(product)
                        }
                    )
                }
            }
        }

        // HEALTH BENEFITS
        item {

            Spacer(modifier = Modifier.height(32.dp))

            SectionHeader(title = "Health Benefits")

            Spacer(modifier = Modifier.height(20.dp))
        }

        items(
            listOf(
                "🌾 Rich in Fiber" to
                        "Improves digestion and gut health.",

                "❤️ Heart Healthy" to
                        "Supports heart and blood pressure.",

                "💪 High Protein" to
                        "Supports muscles and body strength.",

                "🩺 Diabetes Friendly" to
                        "Helps maintain sugar levels."
            )
        ) { benefit ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = benefit.first,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryText
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = benefit.second,
                        fontSize = 16.sp,
                        color = PrimaryText.copy(alpha = 0.7f)
                    )
                }
            }
        }

        item {

            Spacer(modifier = Modifier.height(60.dp))
        }
    }
}

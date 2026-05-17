package com.prajwal.siridhanyahub.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prajwal.siridhanyahub.R
import com.prajwal.siridhanyahub.ui.theme.CardBackground
import com.prajwal.siridhanyahub.ui.theme.PrimaryText

data class FeaturedRecipe(
    val title: String,
    val subtitle: String,
    val image: Int
)

@Composable
fun RecipeCarousel() {

    val recipes = listOf(

        FeaturedRecipe(
            title = "Ragi Dosa",
            subtitle = "Healthy breakfast",
            image = R.drawable.ragi
        ),

        FeaturedRecipe(
            title = "Foxtail Upma",
            subtitle = "Protein rich meal",
            image = R.drawable.foxtail
        ),

        FeaturedRecipe(
            title = "Millet Pongal",
            subtitle = "Traditional energy food",
            image = R.drawable.little_millet
        )
    )

    Column {

        Text(
            text = "Featured Recipes",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryText
        )

        Spacer(modifier = Modifier.height(18.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            items(recipes) { recipe ->

                Card(
                    modifier = Modifier
                        .width(260.dp),

                    shape = RoundedCornerShape(28.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = CardBackground
                    )
                ) {

                    Column {

                        Image(
                            painter = painterResource(recipe.image),
                            contentDescription = recipe.title,

                            modifier = Modifier
                                .fillMaxWidth()
                                .height(170.dp)
                                .clip(
                                    RoundedCornerShape(
                                        topStart = 28.dp,
                                        topEnd = 28.dp
                                    )
                                ),

                            contentScale = ContentScale.Crop
                        )

                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {

                            Text(
                                text = recipe.title,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryText
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = recipe.subtitle,
                                fontSize = 15.sp,
                                color = PrimaryText.copy(alpha = 0.7f)
                            )
                        }
                    }
                }
            }
        }
    }
}

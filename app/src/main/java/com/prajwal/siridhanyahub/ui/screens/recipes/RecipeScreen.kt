package com.prajwal.siridhanyahub.ui.screens.recipes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prajwal.siridhanyahub.R
import com.prajwal.siridhanyahub.ui.components.PremiumRecipeCard
import com.prajwal.siridhanyahub.ui.components.RecipeBannerCard
import com.prajwal.siridhanyahub.ui.components.RecipeCategoryChips
import com.prajwal.siridhanyahub.ui.theme.CreamBackground
import com.prajwal.siridhanyahub.ui.theme.PrimaryText

data class RecipeItem(
    val title: String,
    val subtitle: String,
    val image: Int
)

@Composable
fun RecipeScreen() {

    val recipes = listOf(

        RecipeItem(
            title = "Ragi Dosa",
            subtitle = "Healthy breakfast rich in calcium and protein.",
            image = R.drawable.ragi
        ),

        RecipeItem(
            title = "Foxtail Millet Upma",
            subtitle = "Perfect diabetic-friendly morning meal.",
            image = R.drawable.foxtail
        ),

        RecipeItem(
            title = "Barnyard Millet Pongal",
            subtitle = "Traditional energy-rich South Indian recipe.",
            image = R.drawable.kodo_millet
        ),

        RecipeItem(
            title = "Little Millet Bowl",
            subtitle = "Lightweight healthy lunch option.",
            image = R.drawable.little_millet
        )
    )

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
                text = "Recipe Lab",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Healthy millet recipes crafted for modern nutrition.",
                fontSize = 16.sp,
                color = PrimaryText.copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.height(30.dp))
        }

        // FEATURED BANNER
        item {

            RecipeBannerCard()

            Spacer(modifier = Modifier.height(30.dp))
        }

        // CATEGORY CHIPS
        item {

            RecipeCategoryChips()

            Spacer(modifier = Modifier.height(32.dp))
        }

        // SECTION TITLE
        item {

            Text(
                text = "Trending Recipes",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(20.dp))
        }

        // RECIPE LIST
        items(recipes) { recipe ->

            PremiumRecipeCard(
                title = recipe.title,
                subtitle = recipe.subtitle,
                image = recipe.image
            )

            Spacer(modifier = Modifier.height(22.dp))
        }

        item {

            Spacer(modifier = Modifier.height(60.dp))
        }
    }
}

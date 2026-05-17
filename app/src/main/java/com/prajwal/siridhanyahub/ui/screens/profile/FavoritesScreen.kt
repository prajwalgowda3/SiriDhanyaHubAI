package com.prajwal.siridhanyahub.ui.screens.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prajwal.siridhanyahub.data.model.FavoritesManager
import com.prajwal.siridhanyahub.ui.components.ProductCard

@Composable
fun FavoritesScreen() {

    val favorites =
        FavoritesManager.favoriteProducts

    if (favorites.isEmpty()) {

        EmptyFavoritesScreen()

    } else {

        LazyVerticalGrid(

            columns = GridCells.Fixed(2),

            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),

            contentPadding =
                PaddingValues(bottom = 100.dp),

            horizontalArrangement =
                Arrangement.spacedBy(12.dp),

            verticalArrangement =
                Arrangement.spacedBy(12.dp)

        ) {

            items(favorites) { product ->

                ProductCard(

                    product = product,

                    onProductClick = {

                    }
                )
            }
        }
    }
}

@Composable
fun EmptyFavoritesScreen() {

    Text(
        text = "No favorites yet ❤️",
        fontSize = 22.sp,
        modifier = Modifier.padding(24.dp)
    )
}
package com.prajwal.siridhanyahub.data.model

import androidx.compose.runtime.mutableStateListOf

object FavoritesManager {

    val favoriteProducts =
        mutableStateListOf<Product>()

    fun toggleFavorite(product: Product) {

        if (favoriteProducts.contains(product)) {

            favoriteProducts.remove(product)

        } else {

            favoriteProducts.add(product)
        }
    }

    fun isFavorite(product: Product): Boolean {

        return favoriteProducts.contains(product)
    }
}
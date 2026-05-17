package com.prajwal.siridhanyahub.data.model

import androidx.compose.runtime.mutableStateListOf

object CartManager {

    val cartItems =
        mutableStateListOf<CartItem>()

    fun addToCart(product: Product) {

        val existingItem =
            cartItems.find {
                it.product.id == product.id
            }

        if (existingItem != null) {

            existingItem.quantity++

        } else {

            cartItems.add(
                CartItem(product)
            )
        }
    }

    fun increaseQuantity(item: CartItem) {

        item.quantity++
    }

    fun decreaseQuantity(item: CartItem) {

        if (item.quantity > 1) {

            item.quantity--

        } else {

            cartItems.remove(item)
        }
    }

    fun getTotalPrice(): Double {

        return cartItems.sumOf {

            val price =
                it.product.price
                    .replace("₹", "")
                    .replace("/kg", "")
                    .toDoubleOrNull() ?: 0.0

            price * it.quantity
        }
    }
}
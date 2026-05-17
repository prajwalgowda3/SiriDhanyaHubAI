package com.prajwal.siridhanyahub.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.prajwal.siridhanyahub.data.model.CartItem
import com.prajwal.siridhanyahub.data.model.CartManager
import com.prajwal.siridhanyahub.ui.components.GradientButton
import com.prajwal.siridhanyahub.ui.theme.CardBackground
import com.prajwal.siridhanyahub.ui.theme.MilletGreen
import com.prajwal.siridhanyahub.ui.theme.PrimaryText
import androidx.compose.ui.graphics.Color

@Composable
fun CartScreen(
    onCheckout: () -> Unit
) {

    val cartItems = CartManager.cartItems

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Shopping Cart",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryText
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {

            items(cartItems) { item ->

                CartItemCard(item)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Total: ₹${CartManager.getTotalPrice()}",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MilletGreen
        )

        Spacer(modifier = Modifier.height(16.dp))

        GradientButton(
            text = "Proceed To Checkout",
            onClick = {
                onCheckout()
            }
        )
    }
}

@Composable
fun CartItemCard(
    item: CartItem
) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp),

        shape = RoundedCornerShape(20.dp),

        colors = CardDefaults.cardColors(
            containerColor = CardBackground
        )

    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            horizontalArrangement =
                Arrangement.SpaceBetween,

            verticalAlignment =
                Alignment.CenterVertically

        ) {

            Column {

                Text(
                    text = item.product.name,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = item.product.price,
                    fontSize = 18.sp,
                    color = MilletGreen
                )
            }

            Row(
                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                IconButton(
                    onClick = {
                        CartManager.decreaseQuantity(item)
                    }
                ) {

                    Icon(
                        imageVector = Icons.Default.Remove,
                        contentDescription = null
                    )
                }

                Text(
                    text = item.quantity.toString(),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp)
                )

                IconButton(
                    onClick = {
                        CartManager.increaseQuantity(item)
                    }
                ) {

                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                        tint = MilletGreen
                    )
                }
            }
        }
    }
}

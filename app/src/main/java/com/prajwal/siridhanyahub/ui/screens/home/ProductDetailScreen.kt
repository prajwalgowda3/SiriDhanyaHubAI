package com.prajwal.siridhanyahub.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prajwal.siridhanyahub.data.model.Product
import com.prajwal.siridhanyahub.ui.components.GradientButton
import com.prajwal.siridhanyahub.ui.theme.CreamBackground
import com.prajwal.siridhanyahub.ui.theme.CardBackground
import com.prajwal.siridhanyahub.ui.theme.PrimaryText
import com.prajwal.siridhanyahub.data.model.CartManager
@Composable
fun ProductDetailScreen(
    product: Product,
    onCartClick: () -> Unit
) {

    LazyColumn(

        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
            .padding(20.dp)

    ) {

        item {

            Image(
                painter = painterResource(id = product.image),
                contentDescription = product.name,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .clip(RoundedCornerShape(28.dp)),

                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = product.name,
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = product.price,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = product.description,
                fontSize = 18.sp,
                lineHeight = 28.sp
            )

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "Health Benefits",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            product.benefits.forEach { benefit ->

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 14.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = CardBackground
                    ),

                    shape = RoundedCornerShape(20.dp)

                ) {

                    Text(
                        text = benefit,

                        modifier = Modifier.padding(20.dp),

                        fontSize = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            GradientButton(
                text = "Add To Cart",
                onClick = {
                    CartManager.addToCart(product)
                    onCartClick()
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            GradientButton(
                text = "Buy Now",
                onClick = { }
            )

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

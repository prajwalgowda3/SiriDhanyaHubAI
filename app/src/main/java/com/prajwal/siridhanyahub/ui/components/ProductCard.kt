package com.prajwal.siridhanyahub.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prajwal.siridhanyahub.data.model.Product
import com.prajwal.siridhanyahub.data.model.FavoritesManager
import com.prajwal.siridhanyahub.ui.theme.CardBackground
import com.prajwal.siridhanyahub.ui.theme.FavoriteRed
import com.prajwal.siridhanyahub.ui.theme.MilletGreen
import com.prajwal.siridhanyahub.ui.theme.PrimaryText
import com.prajwal.siridhanyahub.ui.theme.SecondaryText

@Composable
fun ProductCard(
    product: Product,
    onProductClick: (Product) -> Unit
) {

    Card(
        modifier = Modifier
            .width(220.dp)
            .clickable {
                onProductClick(product)
            },
        shape = RoundedCornerShape(28.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = CardBackground
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Box(
                modifier = Modifier.fillMaxWidth()
            ) {

                Image(
                    painter = painterResource(id = product.image),
                    contentDescription = product.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .clip(RoundedCornerShape(22.dp))
                )

                // ✅ REPLACED FAVORITE ICON SECTION
                Icon(
                    imageVector = if (
                        FavoritesManager.isFavorite(product)
                    )
                        Icons.Default.Favorite
                    else
                        Icons.Default.FavoriteBorder,
                    contentDescription = null,
                    tint = if (
                        FavoritesManager.isFavorite(product)
                    )
                        FavoriteRed
                    else
                        SecondaryText,
                    modifier = Modifier
                        .size(28.dp)
                        .clickable {
                            FavoritesManager.toggleFavorite(product)
                        }
                        .align(Alignment.TopEnd)
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = product.name,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = product.description,
                fontSize = 15.sp,
                color = SecondaryText
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = product.price,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = MilletGreen
                )

                Icon(
                    imageVector = Icons.Outlined.ShoppingCart,
                    contentDescription = null,
                    tint = MilletGreen
                )
            }
        }
    }
}

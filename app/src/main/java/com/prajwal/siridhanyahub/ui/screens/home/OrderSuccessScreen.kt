package com.prajwal.siridhanyahub.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Color
import com.prajwal.siridhanyahub.ui.components.GradientButton
import com.prajwal.siridhanyahub.ui.theme.CreamBackground
import com.prajwal.siridhanyahub.ui.theme.MilletGreen
import com.prajwal.siridhanyahub.ui.theme.PrimaryText

@Composable
fun OrderSuccessScreen(
    onContinueShopping: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            tint = MilletGreen,
            modifier = Modifier.size(140.dp)
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Order Placed!",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryText
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Your healthy millet products are on the way 🌾",
            fontSize = 18.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(40.dp))

        GradientButton(
            text = "Continue Shopping"
        ) {
            onContinueShopping()
        }
    }
}

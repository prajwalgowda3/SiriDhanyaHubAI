package com.prajwal.siridhanyahub.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prajwal.siridhanyahub.data.model.CartManager
import com.prajwal.siridhanyahub.ui.components.GradientButton
import com.prajwal.siridhanyahub.ui.theme.CreamBackground
import com.prajwal.siridhanyahub.ui.theme.CardBackground
import com.prajwal.siridhanyahub.ui.theme.MilletGreen
import com.prajwal.siridhanyahub.ui.theme.PrimaryText

@Composable
fun CheckoutScreen(
    onPlaceOrder: () -> Unit
) {

    var address by remember {
        mutableStateOf("")
    }

    var selectedPayment by remember {
        mutableStateOf("Cash On Delivery")
    }

    val total =
        CartManager.getTotalPrice()

    LazyColumn(

        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
            .padding(20.dp),

        verticalArrangement =
            Arrangement.spacedBy(20.dp)

    ) {

        item {

            Text(
                text = "Checkout",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )
        }

        // ADDRESS
        item {

            CheckoutCard {

                Row(
                    horizontalArrangement =
                        Arrangement.spacedBy(10.dp)
                ) {

                    Icon(
                        imageVector =
                            Icons.Default.LocationOn,

                        contentDescription = null,

                        tint = MilletGreen
                    )

                    Text(
                        text = "Delivery Address",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                OutlinedTextField(

                    value = address,

                    onValueChange = {
                        address = it
                    },

                    modifier = Modifier.fillMaxWidth(),

                    placeholder = {
                        Text("Enter delivery address")
                    },

                    shape = RoundedCornerShape(20.dp)
                )
            }
        }

        // PAYMENT
        item {

            CheckoutCard {

                Row(
                    horizontalArrangement =
                        Arrangement.spacedBy(10.dp)
                ) {

                    Icon(
                        imageVector =
                            Icons.Default.Payment,

                        contentDescription = null,

                        tint = MilletGreen
                    )

                    Text(
                        text = "Payment Method",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                PaymentOption(
                    title = "Cash On Delivery",
                    selected = selectedPayment ==
                            "Cash On Delivery"
                ) {

                    selectedPayment =
                        "Cash On Delivery"
                }

                PaymentOption(
                    title = "UPI Payment",
                    selected = selectedPayment ==
                            "UPI Payment"
                ) {

                    selectedPayment =
                        "UPI Payment"
                }

                PaymentOption(
                    title = "Credit / Debit Card",
                    selected = selectedPayment ==
                            "Credit / Debit Card"
                ) {

                    selectedPayment =
                        "Credit / Debit Card"
                }
            }
        }

        // SUMMARY
        item {

            CheckoutCard {

                Text(
                    text = "Order Summary",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(20.dp))

                SummaryRow(
                    label = "Items",
                    value =
                        CartManager.cartItems.size.toString()
                )

                SummaryRow(
                    label = "Delivery",
                    value = "₹40"
                )

                SummaryRow(
                    label = "Total",
                    value = "₹${total + 40}"
                )
            }
        }

        // BUTTON
        item {

            GradientButton(
                text = "Place Order"
            ) {

                onPlaceOrder()
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun CheckoutCard(
    content: @Composable ColumnScope.() -> Unit
) {

    Card(

        shape = RoundedCornerShape(28.dp),

        colors = CardDefaults.cardColors(
            containerColor = CardBackground
        )
    ) {

        Column(
            modifier = Modifier.padding(24.dp),
            content = content
        )
    }
}

@Composable
fun PaymentOption(
    title: String,
    selected: Boolean,
    onSelect: () -> Unit
) {

    Row(

        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),

        horizontalArrangement =
            Arrangement.SpaceBetween
    ) {

        Text(
            text = title,
            fontSize = 18.sp
        )

        RadioButton(
            selected = selected,
            onClick = onSelect
        )
    }
}

@Composable
fun SummaryRow(
    label: String,
    value: String
) {

    Row(

        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),

        horizontalArrangement =
            Arrangement.SpaceBetween
    ) {

        Text(
            text = label,
            fontSize = 18.sp
        )

        Text(
            text = value,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

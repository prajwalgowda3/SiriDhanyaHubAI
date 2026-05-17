package com.prajwal.siridhanyahub.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import com.prajwal.siridhanyahub.firebase.FirebaseAuthManager
import com.prajwal.siridhanyahub.ui.components.AchievementCard
import com.prajwal.siridhanyahub.ui.components.ProfileOptionCard
import com.prajwal.siridhanyahub.ui.components.ProfileStatCard
import com.prajwal.siridhanyahub.ui.theme.CreamBackground
import com.prajwal.siridhanyahub.ui.theme.PrimaryGreen
import com.prajwal.siridhanyahub.ui.theme.PrimaryText

@Composable
fun ProfileScreen(
    navController: NavController
) {

    val user = FirebaseAuth.getInstance().currentUser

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
                text = "Profile",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(30.dp))
        }

        // PROFILE CARD
        item {

            Card(
                modifier = Modifier.fillMaxWidth(),

                shape = androidx.compose.foundation.shape.RoundedCornerShape(32.dp),

                colors = CardDefaults.cardColors(
                    containerColor = Color.Transparent
                )
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    PrimaryGreen,
                                    Color(0xFFA86F3E)
                                )
                            )
                        )
                        .padding(28.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .size(82.dp)
                                .clip(CircleShape)
                                .background(Color.White),

                            contentAlignment = Alignment.Center
                        ) {

                            Text(
                                text = "🌾",
                                fontSize = 34.sp
                            )
                        }

                        Spacer(modifier = Modifier.width(20.dp))

                        Column {

                            Text(
                                text =
                                    user?.displayName
                                        ?: "Prajwal",

                                fontSize = 30.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text =
                                    user?.email
                                        ?: "prajwal@gmail.com",

                                fontSize = 15.sp,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
        }

        // STATS
        item {

            Text(
                text = "Your Insights",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(18.dp))

            LazyRow(
                horizontalArrangement =
                    Arrangement.spacedBy(16.dp)
            ) {

                item {

                    ProfileStatCard(
                        title = "Healthy Meals",
                        value = "48",
                        gradient = listOf(
                            Color(0xFF2E7D32),
                            Color(0xFF66BB6A)
                        )
                    )
                }

                item {

                    ProfileStatCard(
                        title = "Saved Recipes",
                        value = "26",
                        gradient = listOf(
                            Color(0xFFE0913D),
                            Color(0xFFF2B366)
                        )
                    )
                }

                item {

                    ProfileStatCard(
                        title = "Health Score",
                        value = "92%",
                        gradient = listOf(
                            Color(0xFF6A1B9A),
                            Color(0xFFAB47BC)
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }

        // ACHIEVEMENTS
        item {

            Text(
                text = "Achievements",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(18.dp))

            AchievementCard(
                title = "Healthy Streak",
                subtitle = "7 days millet-based diet completed"
            )

            Spacer(modifier = Modifier.height(16.dp))

            AchievementCard(
                title = "Recipe Explorer",
                subtitle = "Tried 15 healthy millet recipes"
            )

            Spacer(modifier = Modifier.height(32.dp))
        }

        // OPTIONS
        item {

            Text(
                text = "Account Settings",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(18.dp))
        }

        items(
            listOf(
                "Saved Recipes" to "View your favorite recipes",
                "Order History" to "Track marketplace orders",
                "Health Goals" to "Manage nutrition preferences",
                "Notifications" to "Customize alerts"
            )
        ) { option ->

            ProfileOptionCard(
                title = option.first,
                subtitle = option.second,

                onClick = {

                }
            )

            Spacer(modifier = Modifier.height(16.dp))
        }

        // LOGOUT
        item {

            Spacer(modifier = Modifier.height(12.dp))

            Button(

                onClick = {

                    FirebaseAuthManager.logout()

                    navController.navigate("login") {

                        popUpTo(0)
                    }
                },

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red
                ),

                shape = androidx.compose.foundation.shape.RoundedCornerShape(22.dp),

                modifier = Modifier
                    .fillMaxWidth()
                    .height(62.dp)
            ) {

                Icon(
                    imageVector = Icons.Default.Logout,
                    contentDescription = null,
                    tint = Color.White
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "Logout",
                    fontSize = 18.sp,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(60.dp))
        }
    }
}
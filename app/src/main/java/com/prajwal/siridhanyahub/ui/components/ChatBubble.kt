package com.prajwal.siridhanyahub.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prajwal.siridhanyahub.ui.theme.PrimaryGreen

@Composable
fun ChatBubble(
    message: String,
    isUser: Boolean
) {

    Row(
        modifier = Modifier.fillMaxWidth(),

        horizontalArrangement =

            if (isUser)
                Arrangement.End
            else
                Arrangement.Start
    ) {

        Column(
            horizontalAlignment =

                if (isUser)
                    Alignment.End
                else
                    Alignment.Start
        ) {

            Box(
                modifier = Modifier
                    .widthIn(max = 280.dp)
                    .background(

                        color =

                            if (isUser)
                                PrimaryGreen
                            else
                                Color.White,

                        shape = RoundedCornerShape(
                            topStart = 24.dp,
                            topEnd = 24.dp,
                            bottomStart =
                                if (isUser) 24.dp else 6.dp,
                            bottomEnd =
                                if (isUser) 6.dp else 24.dp
                        )
                    )
                    .padding(18.dp)
            ) {

                Text(
                    text = message,

                    color =

                        if (isUser)
                            Color.White
                        else
                            Color.Black,

                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text =
                    if (isUser) "You" else "AI Assistant",

                fontSize = 12.sp,

                fontWeight = FontWeight.SemiBold,

                color = Color.Gray
            )
        }
    }
}
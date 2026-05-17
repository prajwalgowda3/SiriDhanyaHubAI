package com.prajwal.siridhanyahub.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import com.prajwal.siridhanyahub.data.model.ChatMessage
import com.prajwal.siridhanyahub.ui.theme.CreamBackground
import com.prajwal.siridhanyahub.ui.theme.CardBackground
import com.prajwal.siridhanyahub.ui.theme.MilletGreen
import com.prajwal.siridhanyahub.ui.theme.PrimaryText
import com.prajwal.siridhanyahub.ai.GeminiManager

@Composable
fun AiAssistantScreen() {

    var message by remember {
        mutableStateOf("")
    }

    val chatMessages =
        remember {
            mutableStateListOf<ChatMessage>()
        }

    val scope =
        rememberCoroutineScope()

    val listState =
        rememberLazyListState()

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
            .padding(16.dp)
    ) {

        Text(
            text = "AI Nutrition Assistant 🤖",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryText
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn(

            modifier = Modifier.weight(1f),

            state = listState,

            verticalArrangement =
                Arrangement.spacedBy(12.dp)
        ) {

            items(chatMessages) { chat ->

                ChatBubble(chat)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            verticalAlignment =
                Alignment.CenterVertically
        ) {

            OutlinedTextField(

                value = message,

                onValueChange = {
                    message = it
                },

                modifier = Modifier.weight(1f),

                placeholder = {
                    Text("Ask nutrition questions...")
                },

                shape = RoundedCornerShape(20.dp)
            )

            Spacer(modifier = Modifier.width(10.dp))

            Button(

                onClick = {

                    if (message.isNotBlank()) {

                        val userMessage =
                            message

                        chatMessages.add(
                            ChatMessage(
                                text = userMessage,
                                isUser = true
                            )
                        )

                        message = ""

                        scope.launch {

                            val response =
                                GeminiManager.getNutritionResponse(
                                    userMessage
                                )

                            chatMessages.add(
                                ChatMessage(
                                    text = response,
                                    isUser = false
                                )
                            )

                            listState.animateScrollToItem(
                                chatMessages.lastIndex
                            )
                        }
                    }
                },

                colors = ButtonDefaults.buttonColors(
                    containerColor =
                        MilletGreen
                )

            ) {

                Text("Send")
            }
        }
    }
}

@Composable
fun ChatBubble(
    chat: ChatMessage
) {

    Row(

        modifier = Modifier.fillMaxWidth(),

        horizontalArrangement =

            if (chat.isUser)
                Arrangement.End
            else
                Arrangement.Start
    ) {

        Card(

            shape = RoundedCornerShape(20.dp),

            colors = CardDefaults.cardColors(

                containerColor =

                    if (chat.isUser)
                        MilletGreen
                    else
                        CardBackground
            )
        ) {

            Text(

                text = chat.text,

                modifier = Modifier.padding(16.dp),

                color =

                    if (chat.isUser)
                        Color.White
                    else
                        PrimaryText,

                fontSize = 16.sp
            )
        }
    }
}

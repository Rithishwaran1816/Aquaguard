package com.example.aquaguard.ui.chatbot

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aquaguard.ui.components.AnimatedBackground
import com.example.aquaguard.ui.components.GlassButton
import com.example.aquaguard.ui.components.GlassCard
import com.example.aquaguard.ui.components.GlassTextField
import com.example.aquaguard.viewmodel.ChatViewModel
import com.example.aquaguard.viewmodel.ChatState

@Composable
fun ChatbotScreen(
    viewModel: ChatViewModel,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var chatInput by remember { mutableStateOf("") }
    val chatMessages = viewModel.messages
    val chatState by viewModel.state.collectAsState()
    val listState = rememberLazyListState()

    // Scroll to bottom when messages change
    LaunchedEffect(chatMessages.size) {
        if (chatMessages.isNotEmpty()) {
            listState.animateScrollToItem(chatMessages.size - 1)
        }
    }

    AnimatedBackground(modifier = modifier) {
        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp)
        ) {
            Text(
                text = "AquaAI Helper",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 24.dp)
            )

            // Scrollable Chat Message History
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxWidth().weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(chatMessages) { messageModel ->
                    val isUser = messageModel.isUser
                    val alignment = if (isUser) Alignment.CenterEnd else Alignment.CenterStart
                    val bubbleColor = if (isUser) Color(0x3D0072FF) else Color(0x24FFFFFF)
                    val borderColor = if (isUser) Color.Cyan.copy(alpha = 0.4f) else Color.White.copy(alpha = 0.2f)

                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = alignment
                    ) {
                        GlassCard(
                            modifier = Modifier.fillMaxWidth(0.82f),
                            glassColor = bubbleColor,
                            borderColor = borderColor
                        ) {
                            Column {
                                Text(
                                    text = if (isUser) "You" else "AquaAI",
                                    color = if (isUser) Color.Cyan else Color.White.copy(alpha = 0.6f),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(bottom = 4.dp)
                                )
                                Text(
                                    text = messageModel.text,
                                    color = Color.White,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }

                if (chatState is ChatState.Loading) {
                    item {
                        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
                            CircularProgressIndicator(color = Color.Cyan, modifier = Modifier.size(24.dp))
                        }
                    }
                }
            }

            if (chatState is ChatState.Error) {
                Text(
                    text = (chatState as ChatState.Error).message,
                    color = Color(0xFFFF5252),
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            // Input Bar at the Bottom
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                GlassTextField(
                    value = chatInput,
                    onValueChange = { 
                        chatInput = it 
                        if (chatState is ChatState.Error) viewModel.clearError()
                    },
                    placeholder = "Ask anything about hydration...",
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                GlassButton(
                    text = "Send",
                    onClick = {
                        if (chatInput.isNotEmpty() && chatState !is ChatState.Loading) {
                            viewModel.sendMessage(chatInput)
                            chatInput = ""
                        }
                    }
                )
            }
        }
    }
}

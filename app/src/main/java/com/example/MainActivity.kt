package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.VideogameAsset
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.ui.AriaViewModel
import com.example.ui.screens.AutoScreen
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.GamesScreen
import com.example.ui.screens.MoodScreen
import com.example.ui.theme.*

class MainActivity : ComponentActivity() {

    private val viewModel: AriaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                var selectedTab by remember { mutableStateOf("chat") }
                var showSettingsDialog by remember { mutableStateOf(false) }

                val sentiment by viewModel.sentiment.collectAsState()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = BgColor,
                    topBar = {
                        AriaHeader(
                            selectedTab = selectedTab,
                            sentimentValue = sentiment,
                            onSettingsClick = { showSettingsDialog = true },
                            onAvatarClick = {
                                viewModel.onTextChanged("Reboot standard systems.")
                                viewModel.sendMessage()
                            }
                        )
                    },
                    bottomBar = {
                        AriaBottomBar(
                            selectedTab = selectedTab,
                            onTabSelected = { selectedTab = it }
                        )
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        when (selectedTab) {
                            "chat" -> ChatScreen(viewModel = viewModel)
                            "games" -> GamesScreen(viewModel = viewModel, onNavigateToChat = { selectedTab = "chat" })
                            "auto" -> AutoScreen(viewModel = viewModel)
                            "mood" -> MoodScreen(viewModel = viewModel)
                        }

                        if (showSettingsDialog) {
                            AriaSettingsDialog(
                                viewModel = viewModel,
                                onDismiss = { showSettingsDialog = false }
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AriaHeader(
    selectedTab: String,
    sentimentValue: String,
    onSettingsClick: () -> Unit,
    onAvatarClick: () -> Unit
) {
    Surface(
        color = BgColor,
        tonalElevation = 8.dp,
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .border(1.5.dp, Primary.copy(alpha = 0.4f), CircleShape)
                        .clickable { onAvatarClick() }
                ) {
                    val avatarUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuC-r5zNHJomQfOKpck8bIenbtIVKSk8SgH1KZVsSIWYPXdRQjZZh7phwDSmf5rjqtuwziZ7QOUqGRgZV5MEumpT3CWZhcpLiaZVuv6U_2UZE89blkbdUMDxHi_lTJ2n34RB6fjlOJBa0CrgptQm65H-RqPAr2lzEoL2UXL_KAtwLe9A4brOWZvfFFgJUfQmqxV1yliTeIXJLGILYd7xf8ABAij7UpEDzR8GVx-3gFaAIFGxau1N1fzuC3tW6rLJzKUzOEoIJZD5F5lV"
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(avatarUrl)
                            .crossfade(true)
                            .build(),
                        contentDescription = "Aria logo avatar",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                Text(
                    text = if (selectedTab == "auto") "Aria's World" else "Aria",
                    color = Primary,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    letterSpacing = (-0.5).sp
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (selectedTab == "chat" || selectedTab == "mood") {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(SurfaceContainerHigh)
                            .border(
                                width = 1.dp,
                                color = OutlineVariant.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(16.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Favorite,
                                contentDescription = null,
                                tint = Primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = sentimentValue,
                                style = MaterialTheme.typography.labelMedium,
                                color = OnSurface,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                IconButton(
                    onClick = onSettingsClick,
                    modifier = Modifier.testTag("settings_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = OnSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun AriaBottomBar(
    selectedTab: String,
    onTabSelected: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .background(BgColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color = OutlineVariant.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(16.dp, 16.dp, 0.dp, 0.dp)
                )
                .padding(vertical = 12.dp, horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val tabs = listOf(
                TabItem(id = "chat", label = "Chat", activeIcon = Icons.Filled.ChatBubble, inactiveIcon = Icons.Filled.ChatBubble),
                TabItem(id = "games", label = "Games", activeIcon = Icons.Filled.VideogameAsset, inactiveIcon = Icons.Filled.VideogameAsset),
                TabItem(id = "auto", label = "Auto", activeIcon = Icons.Filled.SmartToy, inactiveIcon = Icons.Filled.SmartToy),
                TabItem(id = "mood", label = "Mood", activeIcon = Icons.Filled.Psychology, inactiveIcon = Icons.Filled.Psychology)
            )

            tabs.forEach { tab ->
                val isActive = selectedTab == tab.id
                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(if (isActive) Primary.copy(alpha = 0.12f) else Color.Transparent)
                        .clickable { onTabSelected(tab.id) }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .testTag("tab_${tab.id}"),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = if (isActive) tab.activeIcon else tab.inactiveIcon,
                        contentDescription = tab.label,
                        tint = if (isActive) Primary else OnSurfaceVariant.copy(alpha = 0.7f),
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = tab.label,
                        color = if (isActive) Primary else OnSurfaceVariant.copy(alpha = 0.7f),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (isActive) FontWeight.Bold else FontWeight.Medium,
                        fontSize = 11.sp
                    )
                }
            }
        }
    }
}

data class TabItem(
    val id: String,
    val label: String,
    val activeIcon: androidx.compose.ui.graphics.vector.ImageVector,
    val inactiveIcon: androidx.compose.ui.graphics.vector.ImageVector
)

@Composable
fun AriaSettingsDialog(
    viewModel: AriaViewModel,
    onDismiss: () -> Unit
) {
    val currentCustomKey by viewModel.customApiKey.collectAsState()
    var inputKey by remember { mutableStateOf(currentCustomKey) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                "Aria Settings & Key",
                color = OnSurface,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    "To use Aria's live Gemini AI features on your mobile phone, enter your personal Google Gemini API key below.",
                    color = OnSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium
                )

                OutlinedTextField(
                    value = inputKey,
                    onValueChange = { inputKey = it },
                    label = { Text("Gemini API Key") },
                    placeholder = { Text("AIzaSy...") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("api_key_input"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Primary,
                        unfocusedBorderColor = OnSurfaceVariant.copy(alpha = 0.4f),
                        focusedLabelColor = Primary,
                        unfocusedLabelColor = OnSurfaceVariant
                    )
                )

                Text(
                    "If left blank, Aria will run in secure, local offline simulation mode.",
                    color = OnSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall,
                    lineHeight = 16.sp
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(OutlineVariant.copy(alpha = 0.2f))
                )

                Text(
                    "Current Core Architecture:\n• Local SQLite Room DB Sync\n• Responsive Gemini API\n• Autonomous Auto Task Timeline",
                    color = OnSurfaceVariant.copy(alpha = 0.8f),
                    style = MaterialTheme.typography.bodySmall,
                    lineHeight = 18.sp
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    viewModel.saveCustomApiKey(inputKey)
                    onDismiss()
                },
                colors = ButtonDefaults.buttonColors(containerColor = Primary),
                modifier = Modifier.testTag("save_settings_button")
            ) {
                Text("Save & Apply", color = OnPrimary, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text("Cancel", color = OnSurfaceVariant)
            }
        },
        containerColor = SurfaceContainerHigh,
        shape = RoundedCornerShape(24.dp)
    )
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(text = "Hello $name!", modifier = modifier)
}


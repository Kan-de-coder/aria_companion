package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.ui.AriaViewModel
import com.example.ui.theme.*

@Composable
fun MoodScreen(
    viewModel: AriaViewModel,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    val sentiment by viewModel.sentiment.collectAsState()
    val smartToggles by viewModel.smartFlowToggles.collectAsState()

    val joyVal by viewModel.joyProgress.collectAsState()
    val calmVal by viewModel.calmProgress.collectAsState()
    val stressVal by viewModel.stressProgress.collectAsState()
    val curiosityVal by viewModel.curiosityProgress.collectAsState()

    // Helper map for switches
    val activeToggles = remember(smartToggles) {
        smartToggles.associate { it.key to it.isEnabled }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BgColor)
            .verticalScroll(scrollState)
            .padding(16.dp)
            .padding(bottom = 100.dp) // Provide spacing past floating navigation limits
    ) {
        // Title block
        Text(
            text = "Insights & Auto",
            style = MaterialTheme.typography.headlineLarge,
            color = OnSurface,
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp,
            modifier = Modifier.padding(top = 16.dp)
        )
        Text(
            text = "Reflecting your current state and optimizing your flow.",
            style = MaterialTheme.typography.bodyLarge,
            color = OnSurfaceVariant,
            modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
        )

        // Live Sentiment & Emotional Spectrum Bento Grid
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Sentiment Left Hero Card
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(240.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(SurfaceContainerLow)
                    .border(1.dp, OutlineVariant.copy(alpha = 0.15f), RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ) {
                // Background visual glowing ambiance sphere
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .align(Alignment.BottomEnd)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(CyberTeal.copy(alpha = 0.1f), Color.Transparent)
                            )
                        )
                )

                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "LIVE SENTIMENT",
                            style = MaterialTheme.typography.labelSmall,
                            color = CyberTeal,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.2.sp
                        )
                        Text(
                            text = if (sentiment == "Thinking...") "Analyzing..." else sentiment,
                            style = MaterialTheme.typography.headlineMedium,
                            color = OnSurface,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }

                    Text(
                        text = "You're currently in a state of high curiosity and calm. A perfect time for learning.",
                        style = MaterialTheme.typography.bodySmall,
                        color = OnSurfaceVariant,
                        fontSize = 13.sp,
                        lineHeight = 18.sp
                    )
                }

                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = CyberTeal.copy(alpha = 0.40f),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(36.dp)
                )
            }

            // Emotional Spectrum Progress Bars Right Card
            Column(
                modifier = Modifier
                    .weight(1.1f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(SurfaceContainerLow)
                    .border(1.dp, OutlineVariant.copy(alpha = 0.15f), RoundedCornerShape(16.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Emotional Spectrum",
                    style = MaterialTheme.typography.labelMedium,
                    color = OnSurfaceVariant,
                    fontWeight = FontWeight.SemiBold
                )

                // Joy bar
                MoodSpectrumItem(
                    label = "Joy",
                    progress = joyVal,
                    color = Primary,
                    icon = Icons.Default.SentimentVerySatisfied,
                    onProgressChanged = { viewModel.adjustSpectrum("Joy", it) }
                )

                // Calm bar
                MoodSpectrumItem(
                    label = "Calm",
                    progress = calmVal,
                    color = Secondary,
                    icon = Icons.Default.Spa,
                    onProgressChanged = { viewModel.adjustSpectrum("Calm", it) }
                )

                // Stress bar
                MoodSpectrumItem(
                    label = "Stress",
                    progress = stressVal,
                    color = ErrorColor,
                    icon = Icons.Default.Bolt,
                    onProgressChanged = { viewModel.adjustSpectrum("Stress", it) }
                )

                // Curiosity bar
                MoodSpectrumItem(
                    label = "Curiosity",
                    progress = curiosityVal,
                    color = Tertiary,
                    icon = Icons.Default.Lightbulb,
                    onProgressChanged = { viewModel.adjustSpectrum("Curiosity", it) }
                )
            }
        }

        // Smart Flow Automations Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 32.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column {
                    Text(
                        text = "Smart Flow",
                        style = MaterialTheme.typography.headlineMedium,
                        color = OnSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Aria manages these tasks based on your current mood.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = OnSurfaceVariant,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }

                Button(
                    onClick = { viewModel.resetAllSmartFlow() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Primary,
                        contentColor = OnPrimary
                    ),
                    shape = RoundedCornerShape(16.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    modifier = Modifier.testTag("reset_all_button")
                ) {
                    Text(
                        text = "Reset All",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Automation Items List
            val automations = listOf(
                AutomationDef(
                    key = "Email",
                    title = "Email",
                    subtitle = "Summarize and draft priority replies",
                    icon = Icons.Default.Mail,
                    tint = Primary
                ),
                AutomationDef(
                    key = "Messaging (WhatsApp)",
                    title = "Messaging (WhatsApp)",
                    subtitle = "Auto-respond with focus status",
                    icon = Icons.Default.Forum,
                    tint = Secondary
                ),
                AutomationDef(
                    key = "Calendar",
                    title = "Calendar",
                    subtitle = "Reschedule low-priority if stressed",
                    icon = Icons.Default.CalendarMonth,
                    tint = Tertiary
                ),
                AutomationDef(
                    key = "Web Browsing",
                    title = "Web Browsing",
                    subtitle = "Block distractions during deep work",
                    icon = Icons.Default.Language,
                    tint = Outline
                )
            )

            automations.forEach { item ->
                val isChecked = activeToggles[item.key] ?: false
                AutomationToggleCard(
                    def = item,
                    isChecked = isChecked,
                    onCheckedChange = { viewModel.toggleSmartFlow(item.key, it) }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        // Afternoon Refresh Banner Suggestion Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 32.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(SurfaceContainerHigh, SurfaceContainerLow)
                    )
                )
                .border(1.dp, OutlineVariant.copy(alpha = 0.15f), RoundedCornerShape(16.dp))
                .padding(24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "Afternoon Refresh",
                        style = MaterialTheme.typography.headlineSmall,
                        color = OnSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Based on your Curiosity level, Aria recommends a 10-minute deep dive into 'Quantum Biology' or a refreshing nature walk.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = OnSurfaceVariant,
                        lineHeight = 22.sp,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = {
                                viewModel.onTextChanged("I want to explore Quantum Biology!")
                                viewModel.sendMessage()
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Primary,
                                contentColor = OnPrimary
                            ),
                            shape = RoundedCornerShape(20.dp),
                            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)
                        ) {
                            Text(
                                "Explore Topic",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        Button(
                            onClick = { },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SurfaceContainerHighest,
                                contentColor = OnSurface
                            ),
                            shape = RoundedCornerShape(20.dp),
                            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)
                        ) {
                            Text(
                                "Maybe Later",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }

                // Rotated Nature Image box
                Box(
                    modifier = Modifier
                        .size(110.dp)
                        .rotate(4f)
                        .clip(RoundedCornerShape(16.dp))
                        .border(2.dp, OutlineVariant.copy(alpha = 0.4f), RoundedCornerShape(16.dp))
                ) {
                    val leafPhotoUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuCimw5XgQRJukNvvtOfgG2saxvAgjatQ7FOxHd_iE7AEsNS5yxcQxZSQxPCFWsRlZ310MnDjnARGlWHAZJ9F1FF5RFCvFfAgf6eGUMQNm2V-8pJ2vuB1nQKgyc1Gtpd75leR23356bQzAo3i7xuZveceq6bRxc-e-zsfA5iJm55oFXEfHP-bPbw0YMDif08H9XGKzdziBWPSvbdB7aAkftgjUXs5kX5Ubug_zPtcCOjvXVxOUGWIYVBm-cyCflXixNbZDt05CGo9akG"
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(leafPhotoUrl)
                            .crossfade(true)
                            .build(),
                        contentDescription = "Suggested Activity Illustration",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
    }
}

@Composable
fun MoodSpectrumItem(
    label: String,
    progress: Float,
    color: Color,
    icon: ImageVector,
    onProgressChanged: (Float) -> Unit
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color.copy(alpha = 0.8f),
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = OnSurface,
                    fontWeight = FontWeight.Medium
                )
            }
            Text(
                text = "${(progress * 100).toInt()}%",
                style = MaterialTheme.typography.labelSmall,
                color = color,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        // Modern custom interactable bar
        Slider(
            value = progress,
            onValueChange = onProgressChanged,
            colors = SliderDefaults.colors(
                activeTrackColor = color,
                inactiveTrackColor = SurfaceContainerHighest,
                thumbColor = color
            ),
            modifier = Modifier
                .height(24.dp)
                .fillMaxWidth()
        )
    }
}

data class AutomationDef(
    val key: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val tint: Color
)

@Composable
fun AutomationToggleCard(
    def: AutomationDef,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceContainerLow)
            .border(1.dp, OutlineVariant.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
            .clickable { onCheckedChange(!isChecked) }
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(def.tint.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = def.icon,
                    contentDescription = null,
                    tint = def.tint,
                    modifier = Modifier.size(20.dp)
                )
            }

            Column {
                Text(
                    text = def.title,
                    style = MaterialTheme.typography.labelLarge,
                    color = OnSurface,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = def.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = OnSurfaceVariant,
                    lineHeight = 16.sp,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }

        Switch(
            checked = isChecked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = OnPrimary,
                checkedTrackColor = Primary,
                uncheckedThumbColor = OnSurfaceVariant,
                uncheckedTrackColor = SurfaceContainerHighest
            ),
            modifier = Modifier.testTag("toggle_${def.key}")
        )
    }
}

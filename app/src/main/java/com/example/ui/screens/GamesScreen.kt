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
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.AriaViewModel
import com.example.ui.theme.*

@Composable
fun GamesScreen(
    viewModel: AriaViewModel,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BgColor)
            .verticalScroll(scrollState)
            .padding(16.dp)
            .padding(bottom = 100.dp) // Cushion above bottom bars
    ) {
        // Title banner
        Text(
            text = "Games",
            style = MaterialTheme.typography.headlineLarge,
            color = OnSurface,
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp,
            modifier = Modifier.padding(top = 16.dp)
        )
        Text(
            text = "Ready for a challenge? Aria is always up for a match.",
            style = MaterialTheme.typography.bodyLarge,
            color = OnSurfaceVariant,
            modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
        )

        // Strategy Big Card (Gradient)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(SecondaryContainer, Secondary.copy(alpha = 0.8f))
                    )
                )
                .clickable {
                    viewModel.onTextChanged("I want to play Grandmaster Chess against you!")
                    viewModel.sendMessage()
                }
                .padding(20.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Icon(
                        imageVector = Icons.Default.Casino,
                        contentDescription = "Strategy Game",
                        tint = OnSecondaryContainer,
                        modifier = Modifier
                            .size(36.dp)
                            .padding(bottom = 8.dp)
                    )
                    Text(
                        text = "Strategy",
                        style = MaterialTheme.typography.headlineSmall,
                        color = OnSecondaryContainer,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Grandmaster Chess & Tactical Combat",
                        style = MaterialTheme.typography.bodyMedium,
                        color = OnSecondaryContainer.copy(alpha = 0.8f)
                    )
                }

                // Aria Online Avatar Row
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(modifier = Modifier.size(24.dp)) {
                        AsyncImage(
                            model = "https://lh3.googleusercontent.com/aida-public/AB6AXuC-r5zNHJomQfOKpck8bIenbtIVKSk8SgH1KZVsSIWYPXdRQjZZh7phwDSmf5rjqtuwziZ7QOUqGRgZV5MEumpT3CWZhcpLiaZVuv6U_2UZE89blkbdUMDxHi_lTJ2n34RB6fjlOJBa0CrgptQm65H-RqPAr2lzEoL2UXL_KAtwLe9A4brOWZvfFFgJUfQmqxV1yliTeIXJLGILYd7xf8ABAij7UpEDzR8GVx-3gFaAIFGxau1N1fzuC3tW6rLJzKUzOEoIJZD5F5lV",
                            contentDescription = "Aria online",
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape)
                                .border(1.5.dp, Secondary, CircleShape)
                        )
                    }
                    Text(
                        text = "Aria is online",
                        style = MaterialTheme.typography.labelSmall,
                        color = OnSecondaryContainer,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Squares Bento Row (Puzzles + Word Play)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Puzzle Block
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(SurfaceContainerHigh)
                    .border(
                        1.dp,
                        OutlineVariant.copy(alpha = 0.15f),
                        RoundedCornerShape(16.dp)
                    )
                    .clickable {
                        viewModel.onTextChanged("Give me a Jigsaw puzzle challenge!")
                        viewModel.sendMessage()
                    }
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Primary.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Extension,
                        contentDescription = "Puzzles",
                        tint = Primary,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Puzzles",
                    style = MaterialTheme.typography.labelLarge,
                    color = OnSurface,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "DAILY DROP",
                    style = MaterialTheme.typography.labelSmall,
                    color = Primary,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.2.sp,
                    modifier = Modifier.padding(top = 4.dp),
                    fontSize = 11.sp
                )
            }

            // Word Games Block
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(SurfaceContainerLow)
                    .border(
                        1.dp,
                        OutlineVariant.copy(alpha = 0.15f),
                        RoundedCornerShape(16.dp)
                    )
                    .clickable {
                        viewModel.onTextChanged("Let's play Spelling Bee / Spelling word match!")
                        viewModel.sendMessage()
                    }
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Secondary.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Spellcheck,
                        contentDescription = "Word Play",
                        tint = Secondary,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Word Play",
                    style = MaterialTheme.typography.labelLarge,
                    color = OnSurface,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "SPELLING BEE",
                    style = MaterialTheme.typography.labelSmall,
                    color = Secondary,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.2.sp,
                    modifier = Modifier.padding(top = 4.dp),
                    fontSize = 11.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Horizontal Story Roleplay Card
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(SurfaceContainerLow)
                .border(1.dp, OutlineVariant.copy(alpha = 0.15f), RoundedCornerShape(16.dp))
                .clickable {
                    viewModel.onTextChanged("Let's start our interactive story roleplay session.")
                    viewModel.sendMessage()
                }
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Story Roleplay",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Tertiary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                )
                Text(
                    text = "Embark on a text-based odyssey guided by Aria.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OnSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(TertiaryContainer.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.AutoStories,
                    contentDescription = null,
                    tint = Tertiary,
                    modifier = Modifier.size(28.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Dash bordered Solo Training Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(SurfaceContainerLowest.copy(alpha = 0.5f))
                .border(
                    width = 1.dp,
                    color = Primary.copy(alpha = 0.25f),
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Circular avatar with sleep badge overlay
                Box(
                    modifier = Modifier.size(72.dp)
                ) {
                    AsyncImage(
                        model = "https://lh3.googleusercontent.com/aida-public/AB6AXuBe5zYAqKor2a52IZ_zI_7FC-pPr_RSn5NGstHvAG2un1stWo3jDLTVQP-_m-1UEMkz9FGnmT-cy-mh9znbQ7le_ly6UokohkjU-01QUm5LuNmdNL-v_JZzQieolChjUNH56Nm8W0Fu6b-FzrCRgfclsFAPmGqx3fmn_a9_bDvFQmdmy5p-MMmEhsA_1_USf2pWgSvss4oye6_pdbrRoiAWMp0zPKBHoE25Y-0lKMvnmiG4X9wCDhk4j99DaAQy2TkF8MZSyjOtHF_o",
                        contentDescription = "Aria solo avatar",
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape)
                            .border(2.dp, SecondaryContainer, CircleShape)
                    )

                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(20.dp)
                            .clip(CircleShape)
                            .background(Secondary)
                            .border(1.dp, SurfaceContainerLowest, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Bedtime,
                            contentDescription = "Offline / Solo Training",
                            tint = OnSecondary,
                            modifier = Modifier.size(10.dp)
                        )
                    }
                }

                Column {
                    Text(
                        text = "Aria’s Solo Training",
                        style = MaterialTheme.typography.titleLarge,
                        color = OnSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "When you're away, Aria practices strategy and explores new narratives to stay sharp for your next game night.",
                        style = MaterialTheme.typography.bodySmall,
                        color = OnSurfaceVariant,
                        fontSize = 13.sp,
                        lineHeight = 18.sp,
                        modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(SurfaceContainerHigh)
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text(
                                "Level 42 Strategist",
                                color = Primary,
                                style = MaterialTheme.typography.labelSmall,
                                fontSize = 11.sp
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(SurfaceContainerHigh)
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text(
                                "Awaiting Your Return",
                                color = Secondary,
                                style = MaterialTheme.typography.labelSmall,
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

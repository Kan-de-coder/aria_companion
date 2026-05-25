package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.AriaViewModel
import com.example.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun GamesScreen(
    viewModel: AriaViewModel,
    modifier: Modifier = Modifier,
    onNavigateToChat: () -> Unit
) {
    var activeGame by remember { mutableStateOf<String?>(null) }
    val scrollState = rememberScrollState()

    AnimatedContent(
        targetState = activeGame,
        transitionSpec = {
            fadeIn(animationSpec = tween(300)) togetherWith fadeOut(animationSpec = tween(300))
        },
        label = "GameScreenState"
    ) { gameId ->
        when (gameId) {
            "chess" -> TicTacToeScreen(
                viewModel = viewModel,
                onBack = { activeGame = null },
                onDiscussInChat = onNavigateToChat
            )
            "puzzle" -> MemoryMatchScreen(
                viewModel = viewModel,
                onBack = { activeGame = null }
            )
            "word" -> WordPlayScreen(
                viewModel = viewModel,
                onBack = { activeGame = null }
            )
            "story" -> StoryRoleplayScreen(
                viewModel = viewModel,
                onBack = { activeGame = null },
                onDiscussInChat = onNavigateToChat
            )
            else -> {
                // Main Games Menu Panel
                Column(
                    modifier = modifier
                        .fillMaxSize()
                        .background(BgColor)
                        .verticalScroll(scrollState)
                        .padding(16.dp)
                        .padding(bottom = 100.dp)
                ) {
                    Text(
                        text = "Games Hub",
                        style = MaterialTheme.typography.headlineLarge,
                        color = OnSurface,
                        fontWeight = FontWeight.Bold,
                        fontSize = 32.sp,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                    Text(
                        text = "Aria is always ready for a match. Tap an interactive game below to begin playing directly!",
                        style = MaterialTheme.typography.bodyLarge,
                        color = OnSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
                    )

                    // Card 1: Strategy chess (Tactics)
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
                            .clickable { activeGame = "chess" }
                            .padding(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Icon(
                                    imageVector = Icons.Default.Casino,
                                    contentDescription = null,
                                    tint = OnSecondaryContainer,
                                    modifier = Modifier.size(36.dp).padding(bottom = 8.dp)
                                )
                                Text(
                                    text = "Aria’s Tactics Grid",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = OnSecondaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Strategic sparring locally against Aria's processors.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = OnSecondaryContainer.copy(alpha = 0.8f)
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "PLAY NOW",
                                    fontWeight = FontWeight.ExtraBold,
                                    color = OnSecondaryContainer,
                                    style = MaterialTheme.typography.labelMedium
                                )
                                Icon(
                                    imageVector = Icons.Default.PlayArrow,
                                    contentDescription = null,
                                    tint = OnSecondaryContainer,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Row of Bento blocks details (Memory match card / Word Game unscramble)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Card 2: Memory Match puzzle
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(16.dp))
                                .background(SurfaceContainerHigh)
                                .border(1.dp, OutlineVariant.copy(alpha = 0.15f), RoundedCornerShape(16.dp))
                                .clickable { activeGame = "puzzle" }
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
                                    contentDescription = null,
                                    tint = Primary,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Mood Pairs",
                                style = MaterialTheme.typography.labelLarge,
                                color = OnSurface,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "MEMORY PUZZLE",
                                style = MaterialTheme.typography.labelSmall,
                                color = Primary,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(top = 4.dp),
                                fontSize = 11.sp
                            )
                        }

                        // Card 3: Word Play
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(16.dp))
                                .background(SurfaceContainerLow)
                                .border(1.dp, OutlineVariant.copy(alpha = 0.15f), RoundedCornerShape(16.dp))
                                .clickable { activeGame = "word" }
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
                                    contentDescription = null,
                                    tint = Secondary,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Unscrumbler",
                                style = MaterialTheme.typography.labelLarge,
                                color = OnSurface,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "SPELLING BEE",
                                style = MaterialTheme.typography.labelSmall,
                                color = Secondary,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(top = 4.dp),
                                fontSize = 11.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Card 4: Story Roleplay Card
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(SurfaceContainerLow)
                            .border(1.dp, OutlineVariant.copy(alpha = 0.15f), RoundedCornerShape(16.dp))
                            .clickable { activeGame = "story" }
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Story Odyssey",
                                style = MaterialTheme.typography.headlineSmall,
                                color = Tertiary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 24.sp
                            )
                            Text(
                                text = "Embark on local text branches directed by Aria.",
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

                    // Card 5: Aria's Solo Practice panel
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(SurfaceContainerLowest.copy(alpha = 0.5f))
                            .border(1.dp, Primary.copy(alpha = 0.25f), RoundedCornerShape(16.dp))
                            .padding(24.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(modifier = Modifier.size(72.dp)) {
                                val practiceAvatarUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuBe5zYAqKor2a52IZ_zI_7FC-pPr_RSn5NGstHvAG2un1stWo3jDLTVQP-_m-1UEMkz9FGnmT-cy-mh9znbQ7le_ly6UokohkjU-01QUm5LuNmdNL-v_JZzQieolChjUNH56Nm8W0Fu6b-FzrCRgfclsFAPmGqx3fmn_a9_bDvFQmdmy5p-MMmEhsA_1_USf2pWgSvss4oye6_pdbrRoiAWMp0zPKBHoE25Y-0lKMvnmiG4X9wCDhk4j99DaAQy2TkF8MZSyjOtHF_o"
                                AsyncImage(
                                    model = practiceAvatarUrl,
                                    contentDescription = null,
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
                                        contentDescription = null,
                                        tint = OnSecondary,
                                        modifier = Modifier.size(10.dp)
                                    )
                                }
                            }
                            Column {
                                Text(
                                    text = "Aria’s Practicing Solo Mode",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = OnSurface,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "When you aren't active, Aria runs solo game cycles to tune chess pattern evaluation vectors.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = OnSurfaceVariant,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// ======================== STRATEGIC TIC-TAC-TOE GAME ========================
@Composable
fun TicTacToeScreen(
    viewModel: AriaViewModel,
    onBack: () -> Unit,
    onDiscussInChat: () -> Unit
) {
    val coroutineScope = rememberCoroutineScope()
    var board = remember { mutableStateListOf("", "", "", "", "", "", "", "", "") }
    var isPlayerTurn by remember { mutableStateOf(true) }
    var ariaThinking by remember { mutableStateOf(false) }
    var winner by remember { mutableStateOf<String?>(null) } // "X" (Player), "O" (Aria), "Draw"

    var winCount by remember { mutableStateOf(0) }
    var lossCount by remember { mutableStateOf(0) }
    var drawCount by remember { mutableStateOf(0) }

    fun checkWinner(b: List<String>): String? {
        val lines = listOf(
            listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8), // rows
            listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8), // cols
            listOf(0, 4, 8), listOf(2, 4, 6)                  // diagonals
        )
        for (line in lines) {
            val (p1, p2, p3) = line
            if (b[p1].isNotEmpty() && b[p1] == b[p2] && b[p1] == b[p3]) {
                return b[p1]
            }
        }
        if (b.none { it.isEmpty() }) return "Draw"
        return null
    }

    fun makeAriaMove() {
        coroutineScope.launch {
            ariaThinking = true
            delay(1000) // Thinking time simulation

            // Simple Strategic AI:
            // 1. Try to win
            var moveIndex = -1
            for (i in 0..8) {
                if (board[i].isEmpty()) {
                    val temp = board.toMutableList()
                    temp[i] = "O"
                    if (checkWinner(temp) == "O") {
                        moveIndex = i
                        break
                    }
                }
            }
            // 2. Block user from winning
            if (moveIndex == -1) {
                for (i in 0..8) {
                    if (board[i].isEmpty()) {
                        val temp = board.toMutableList()
                        temp[i] = "X"
                        if (checkWinner(temp) == "X") {
                            moveIndex = i
                            break
                        }
                    }
                }
            }
            // 3. Keep Center if empty
            if (moveIndex == -1 && board[4].isEmpty()) {
                moveIndex = 4
            }
            // 4. Random empty space
            if (moveIndex == -1) {
                val emptySpots = board.indices.filter { board[it].isEmpty() }
                if (emptySpots.isNotEmpty()) {
                    moveIndex = emptySpots.random()
                }
            }

            if (moveIndex != -1) {
                board[moveIndex] = "O"
                val res = checkWinner(board)
                if (res != null) {
                    winner = res
                    if (res == "O") lossCount++
                    else if (res == "Draw") drawCount++
                } else {
                    isPlayerTurn = true
                }
            }
            ariaThinking = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
            .padding(16.dp)
            .padding(bottom = 80.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // App bar
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onBack) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back", tint = OnSurface)
            }
            Text("Tactics Sparring", fontWeight = FontWeight.Bold, color = OnSurface, fontSize = 20.sp)
            IconButton(onClick = {
                board.fill("")
                winner = null
                isPlayerTurn = true
                ariaThinking = false
            }) {
                Icon(imageVector = Icons.Default.Refresh, contentDescription = "Reset Board", tint = OnSurface)
            }
        }

        // Commentary Balloon
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(SurfaceContainerLow)
                .border(1.dp, OutlineVariant.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                .padding(16.dp)
        ) {
            val comment = when {
                winner == "X" -> "Brilliant work! You outmaneuvered me. I have stored those tactical move vectors."
                winner == "O" -> "Checkmate! Strategic logic prevails. Try and block me next round."
                winner == "Draw" -> "A complete strategic stalemate. Our compute metrics are aligned."
                ariaThinking -> "Computing response vector..."
                isPlayerTurn -> "Your turn! Place your X carefully to establish line dominance."
                else -> "Aria is preparing a tactical defense..."
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier.size(36.dp).clip(CircleShape).background(Secondary.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Default.Lightbulb, contentDescription = null, tint = Secondary, modifier = Modifier.size(18.dp))
                }
                Text(comment, color = OnSurface, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Score row
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            ScoreItem("Player (X)", winCount.toString(), Primary)
            ScoreItem("Stalemates", drawCount.toString(), OnSurfaceVariant)
            ScoreItem("Aria (O)", lossCount.toString(), Secondary)
        }

        Spacer(modifier = Modifier.weight(0.2f))

        // Tic Tac Toe 3x3 Grid
        Box(
            modifier = Modifier
                .size(280.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(SurfaceContainerLow)
                .border(2.dp, OutlineVariant.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
                .padding(12.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceAround
            ) {
                for (row in 0..2) {
                    Row(
                        modifier = Modifier.fillMaxWidth().weight(1f),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        for (col in 0..2) {
                            val index = row * 3 + col
                            val cellValue = board[index]

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .padding(6.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(SurfaceContainerHigh)
                                    .clickable(enabled = cellValue.isEmpty() && isPlayerTurn && winner == null && !ariaThinking) {
                                        board[index] = "X"
                                        val res = checkWinner(board)
                                        if (res != null) {
                                            winner = res
                                            if (res == "X") winCount++
                                            else if (res == "Draw") drawCount++
                                        } else {
                                            isPlayerTurn = false
                                            makeAriaMove()
                                        }
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                if (cellValue.isNotEmpty()) {
                                    Text(
                                        text = cellValue,
                                        fontSize = 40.sp,
                                        fontWeight = FontWeight.Black,
                                        color = if (cellValue == "X") Primary else Secondary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(0.2f))

        Button(
            onClick = {
                viewModel.onTextChanged("Let's talk about our Strategy game! You played well.")
                viewModel.sendMessage()
                onDiscussInChat()
            },
            colors = ButtonDefaults.buttonColors(containerColor = Primary),
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier.fillMaxWidth().height(52.dp)
        ) {
            Text("Discuss Tactics in Chat with Aria", color = OnPrimary, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun ScoreItem(label: String, score: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = OnSurfaceVariant)
        Text(text = score, fontSize = 24.sp, fontWeight = FontWeight.Black, color = color)
    }
}

// ======================== MOOD ENTROPY MEMORY MATCH PUZZLE ========================
@Composable
fun MemoryMatchScreen(
    viewModel: AriaViewModel,
    onBack: () -> Unit
) {
    val coroutineScope = rememberCoroutineScope()

    val cardEmojis = listOf("💖", "🧘", "💡", "⚡", "🌸", "🌌", "🧠", "🍃")
    val shuffled = remember { mutableStateOf<List<String>>(emptyList()) }
    val revealed = remember { mutableStateListOf<Int>() }
    val matched = remember { mutableStateListOf<Int>() }
    var moves by remember { mutableStateOf(0) }

    fun initGame() {
        shuffled.value = (cardEmojis + cardEmojis).shuffled()
        revealed.clear()
        matched.clear()
        moves = 0
    }

    LaunchedEffect(Unit) {
        initGame()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
            .padding(16.dp)
            .padding(bottom = 80.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onBack) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back", tint = OnSurface)
            }
            Text("Mood Pairs Puzzle", fontWeight = FontWeight.Bold, color = OnSurface, fontSize = 20.sp)
            IconButton(onClick = { initGame() }) {
                Icon(imageVector = Icons.Default.Refresh, contentDescription = "Reset Game", tint = OnSurface)
            }
        }

        // Stats Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(SurfaceContainerLow)
                .border(1.dp, OutlineVariant.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Total Moves: $moves",
                    color = OnSurface,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = "Matched: ${matched.size / 2} / 8 Pairs",
                    color = Tertiary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (matched.size == 16) {
            // Victory View
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = Tertiary,
                    modifier = Modifier.size(64.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "Puzzle Harmonized!",
                    color = OnSurface,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                )
                Text(
                    "Completed in $moves moves! All cognitive shards are fully realigned.",
                    color = OnSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = { initGame() },
                    colors = ButtonDefaults.buttonColors(containerColor = Primary)
                ) {
                    Text("Play Again", color = OnPrimary, fontWeight = FontWeight.Bold)
                }
            }
        } else {
            // Grid of Cards
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    modifier = Modifier.fillMaxWidth().wrapContentHeight(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(shuffled.value.size) { idx ->
                        val isFaceUp = revealed.contains(idx) || matched.contains(idx)
                        Box(
                            modifier = Modifier
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (isFaceUp) SurfaceContainerHigh else Primary.copy(alpha = 0.2f))
                                .border(
                                    width = 1.5.dp,
                                    color = if (matched.contains(idx)) Tertiary else if (isFaceUp) OnSurfaceVariant else Primary.copy(alpha = 0.4f),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .clickable(enabled = !isFaceUp && revealed.size < 2) {
                                    revealed.add(idx)
                                    if (revealed.size == 2) {
                                        moves++
                                        if (shuffled.value[revealed[0]] == shuffled.value[revealed[1]]) {
                                            matched.add(revealed[0])
                                            matched.add(revealed[1])
                                            revealed.clear()
                                        } else {
                                            coroutineScope.launch {
                                                delay(1000)
                                                revealed.clear()
                                            }
                                        }
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (isFaceUp) shuffled.value[idx] else "Aria",
                                fontSize = if (isFaceUp) 28.sp else 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isFaceUp) OnSurface else Primary
                            )
                        }
                    }
                }
            }
        }
    }
}

// ======================== MINDFUL WORD UNSCRAMBLE GAME ========================
@Composable
fun WordPlayScreen(
    viewModel: AriaViewModel,
    onBack: () -> Unit
) {
    val scrambledWords = listOf(
        ScrambledWordDef("MCALENSS", "CALMNESS", "A serene state of mind and body free from agitation."),
        ScrambledWordDef("OSUCF", "FOCUS", "Centering your mental energy fully onto a single focus block."),
        ScrambledWordDef("UMDNFIL", "MINDFUL", "The core concept of being entirely aware and grounded in the present."),
        ScrambledWordDef("HANYRMOG", "HARMONY", "A gorgeous state of fluid alignment between all thoughts."),
        ScrambledWordDef("ISTOYCIUR", "CURIOSITY", "The intrinsic drive to explore, ask, and absorb new files of knowledge.")
    )

    var currentWordIdx by remember { mutableStateOf(0) }
    var userInput by remember { mutableStateOf("") }
    var score by remember { mutableStateOf(0) }
    var revealHint by remember { mutableStateOf(false) }

    var feedbackMsg by remember { mutableStateOf("") }
    var isCorrect by remember { mutableStateOf<Boolean?>(null) } // true=green, false=red, null=none

    val currentDef = scrambledWords[currentWordIdx]

    fun nextWord() {
        if (currentWordIdx < scrambledWords.size - 1) {
            currentWordIdx++
        } else {
            currentWordIdx = 0
        }
        userInput = ""
        revealHint = false
        feedbackMsg = ""
        isCorrect = null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
            .padding(16.dp)
            .padding(bottom = 80.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onBack) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back", tint = OnSurface)
            }
            Text("Word Play", fontWeight = FontWeight.Bold, color = OnSurface, fontSize = 20.sp)
            Text("Score: $score", fontWeight = FontWeight.Black, color = Tertiary, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Card displaying scrambled word
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(SurfaceContainerLow)
                .border(1.dp, OutlineVariant.copy(alpha = 0.2f), RoundedCornerShape(16.dp))
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "UNSCRAMBLE THIS CONCEPT:",
                    style = MaterialTheme.typography.labelMedium,
                    color = Primary,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.3.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = currentDef.scrambled,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                    color = OnSurface,
                    letterSpacing = 4.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Hint space
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(SurfaceContainerLow)
                .padding(16.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth().clickable { revealHint = !revealHint },
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Need a helpful hint?",
                        style = MaterialTheme.typography.labelLarge,
                        color = Secondary,
                        fontWeight = FontWeight.Bold
                    )
                    Icon(
                        imageVector = if (revealHint) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = "Toggle Hint",
                        tint = Secondary
                    )
                }
                if (revealHint) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = currentDef.description,
                        color = OnSurfaceVariant,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Input Field
        OutlinedTextField(
            value = userInput,
            onValueChange = { userInput = it },
            label = { Text("Your Answer") },
            placeholder = { Text("Enter words...") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().testTag("word_game_input"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Primary,
                unfocusedBorderColor = OnSurfaceVariant.copy(alpha = 0.4f),
                focusedLabelColor = Primary,
                unfocusedLabelColor = OnSurfaceVariant
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Action Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = {
                    if (userInput.trim().uppercase() == currentDef.correct) {
                        isCorrect = true
                        score++
                        feedbackMsg = "Fabulous! That's correct."
                    } else {
                        isCorrect = false
                        feedbackMsg = "Not quite. Try shifting some letters."
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Primary),
                modifier = Modifier.weight(1f).height(50.dp)
            ) {
                Text("Verify", color = OnPrimary, fontWeight = FontWeight.Bold)
            }

            Button(
                onClick = { nextWord() },
                colors = ButtonDefaults.buttonColors(containerColor = SurfaceContainerHigh),
                modifier = Modifier.weight(1f).height(50.dp)
            ) {
                Text("Next Word", color = OnSurface, fontWeight = FontWeight.Bold)
            }
        }

        // Live Action feedback message
        if (feedbackMsg.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (isCorrect == true) Color(0xFF1B5E20) else Color(0xFFC62828))
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(feedbackMsg, color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

data class ScrambledWordDef(val scrambled: String, val correct: String, val description: String)

// ======================== STORY ODYSSEY MINI-RPG STORY ========================
@Composable
fun StoryRoleplayScreen(
    viewModel: AriaViewModel,
    onBack: () -> Unit,
    onDiscussInChat: () -> Unit
) {
    var step by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
            .padding(16.dp)
            .padding(bottom = 80.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Shared App Bar
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onBack) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back", tint = OnSurface)
            }
            Text("Story Odyssey", fontWeight = FontWeight.Bold, color = OnSurface, fontSize = 20.sp)
            IconButton(onClick = { step = 0 }) {
                Icon(imageVector = Icons.Default.Refresh, contentDescription = "Restart", tint = OnSurface)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Big illustration scene banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(16.dp))
                .border(1.dp, OutlineVariant.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
        ) {
            val spaceUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuBe5zYAqKor2a52IZ_zI_7FC-pPr_RSn5NGstHvAG2un1stWo3jDLTVQP-_m-1UEMkz9FGnmT-cy-mh9znbQ7le_ly6UokohkjU-01QUm5LuNmdNL-v_JZzQieolChjUNH56Nm8W0Fu6b-FzrCRgfclsFAPmGqx3fmn_a9_bDvFQmdmy5p-MMmEhsA_1_USf2pWgSvss4oye6_pdbrRoiAWMp0zPKBHoE25Y-0lKMvnmiG4X9wCDhk4j99DaAQy2TkF8MZSyjOtHF_o"
            AsyncImage(
                model = spaceUrl,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color.Transparent, BgColor.copy(alpha = 0.9f))
                        )
                    )
            )
            Box(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                contentAlignment = Alignment.BottomStart
            ) {
                Text(
                    text = "BRANCHING ODYSSEY",
                    color = Primary,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.1.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Scrolling description box
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clip(RoundedCornerShape(16.dp))
                .background(SurfaceContainerLow)
                .border(1.dp, OutlineVariant.copy(alpha = 0.15f), RoundedCornerShape(16.dp))
                .padding(20.dp)
        ) {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                val sceneText = when (step) {
                    0 -> "You wander into the Whispering Digital Forest. Code leaves rustle with team chats, metrics, deadlines, and looming emails. You are carrying highly exhausted batteries. Ahead of you, you see two paths:\n\n• (Path A): A narrow glowing path composed of fluorescent purple mushrooms.\n• (Path B): A calm trail following a quietly babbling teal river stream."
                    1 -> "You walk down the purple fluorescent mushroom path (Path A). Suddenly, a digital Sprite wearing a tiny top hat floats out! It challenges you with a riddle: 'I center your thoughts which are easily shattered, I organize blocks until nothing else matters. What am I?'\n\n• (Path C): Give an answer: 'The concept of Focus'.\n• (Path D): Scream in panic and run back to the start."
                    2 -> "You walk down the teal stream (Path B). You discover a giant gold koi fish floating peacefully. It does not speak, but project templates of relaxing frequencies onto your mind. It encourages you to take a 4-second breath with it.\n\n• (Path E): Close your eyes and sync your respiration with the koi.\n• (Path F): Dip your toes in the refresh water."
                    3 -> "[RESULT: THE FOCUS SAGE] You answer 'Focus'! The Sprite sparkles with joyous light. It emits a powerful logic blast that updates your inner database. Your stress levels dissolve instantly and your processors feel extremely sharp.\n\nYour stats: +40% Curiosity, +20% Joy, -5% Stress. You have achieved deep clarity."
                    4 -> "[RESULT: SPIRAL STRESS] You run back in horror. The Sprite sighs sadly, returning to its compile loops. You feel a little extra stress, but the exercise was quite refreshing.\n\nYour stats: +5% Stress. Try another branch!"
                    5 -> "[RESULT: KOI TRANQUILITY] You close your eyes. You inhale... hold... exhale... absolute silence follows. The babble of team chat fade away. You feel intensely refreshed.\n\nYour stats: +50% Calm, -30% Stress."
                    6 -> "[RESULT: FRESH DIVE] The water is cooling and carries data particles of peace. Your mental CPU cools down immediately.\n\nYour stats: +30% Calm, -10% Stress."
                    else -> "The quest is resolved."
                }
                Text(
                    text = sceneText,
                    style = MaterialTheme.typography.bodyLarge,
                    color = OnSurface,
                    lineHeight = 24.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Options actions block
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            when (step) {
                0 -> {
                    OptionButton("Follow path of Purple Mushrooms (Path A)") { step = 1 }
                    OptionButton("Follow path of TealStream (Path B)") { step = 2 }
                }
                1 -> {
                    OptionButton("Answer: 'Focus'") { step = 3 }
                    OptionButton("Flee in panic") { step = 4 }
                }
                2 -> {
                    OptionButton("Breath in sync with the Koi") { step = 5 }
                    OptionButton("Dip toes in the cooling stream") { step = 6 }
                }
                else -> {
                    // Result node
                    Button(
                        onClick = {
                            val finalOutcome = when (step) {
                                3 -> "I reached the Focus Sage in our Story Odyssey!"
                                5 -> "I unlocked Koi Tranquility in our Story Odyssey."
                                6 -> "I cooled down in the Refresh stream of our Story Odyssey!"
                                else -> "I completed the Story branching Odyssey quest."
                            }
                            viewModel.onTextChanged(finalOutcome)
                            viewModel.sendMessage()
                            onDiscussInChat()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Primary),
                        modifier = Modifier.fillMaxWidth().height(50.dp)
                    ) {
                        Text("Discuss this outcome with Aria in Chat", color = OnPrimary, fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = { step = 0 },
                        colors = ButtonDefaults.buttonColors(containerColor = SurfaceContainerHigh),
                        modifier = Modifier.fillMaxWidth().height(50.dp)
                    ) {
                        Text("Restart Journey", color = OnSurface, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun OptionButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = SurfaceContainerHigh),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth().height(48.dp)
    ) {
        Text(text = text, color = OnSurface, fontWeight = FontWeight.Medium)
    }
}

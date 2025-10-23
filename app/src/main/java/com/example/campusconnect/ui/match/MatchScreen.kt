package com.example.campusconnect.ui.match

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.campusconnect.data.DummyData
import com.example.campusconnect.data.User
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.launch

@Composable
fun MatchScreen(navController: NavController) {
    var profiles by remember { mutableStateOf(DummyData.users.shuffled()) }
    val scope = rememberCoroutineScope()

    // A key for each card to ensure the swipe state is reset
    val swipeTrigger = remember(profiles.firstOrNull()?.name) { Channel<SwipeDirection>(Channel.CONFLATED) }

    fun handleSwipe(direction: SwipeDirection) {
        // In a real app, you'd handle the like/pass action here
        profiles = profiles.drop(1)
        if (profiles.isEmpty()) {
            profiles = DummyData.users.shuffled()
        }
    }

    val darkPurple = Color(0xFF1A001A)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(darkPurple),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            if (profiles.isEmpty()) {
                Text("No more profiles to show.", fontSize = 20.sp, color = Color.White)
            } else {
                // The card at the back, visible for the stack effect
                if (profiles.size > 1) {
                    ProfileCard(
                        profile = profiles[1],
                        modifier = Modifier
                            .fillMaxSize()
                            .scale(0.95f)
                    )
                }

                key(profiles.first().name) {
                    SwipeableCard(
                        onSwiped = { direction -> handleSwipe(direction) },
                        swipeTrigger = swipeTrigger
                    ) {
                        ProfileCard(profile = profiles.first(), modifier = Modifier.fillMaxSize())
                    }
                }
            }
        }

        if (profiles.isNotEmpty()) {
            ActionButtons(
                onPass = { scope.launch { swipeTrigger.trySend(SwipeDirection.LEFT) } },
                onSuperLike = { handleSwipe(SwipeDirection.RIGHT) }, // Super like just swipes right for now
                onLike = { scope.launch { swipeTrigger.trySend(SwipeDirection.RIGHT) } }
            )
        }
    }
}

@Composable
fun ProfileCard(profile: User, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .padding(16.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
    ) {
        Box {
            Image(
                painter = painterResource(id = profile.profilePic),
                contentDescription = "Profile Photo",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black),
                            startY = 400f
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Bottom
            ) {
                Text("${profile.name}, ${profile.age}", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text(profile.course, color = Color.White, fontSize = 18.sp)
                Text(profile.bio, color = Color.White, fontSize = 16.sp, modifier = Modifier.padding(top = 8.dp))
                Spacer(modifier = Modifier.height(16.dp))
                Row {
                    profile.interests.forEach { interest ->
                        Text(
                            text = interest,
                            color = Color.White,
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .background(Color.White.copy(alpha = 0.3f), shape = RoundedCornerShape(16.dp))
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ActionButtons(onPass: () -> Unit, onSuperLike: () -> Unit, onLike: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        FloatingActionButton(
            onClick = onPass,
            containerColor = Color.White,
            contentColor = Color.Red,
            modifier = Modifier.size(56.dp),
            shape = CircleShape
        ) {
            Icon(Icons.Default.Close, contentDescription = "Pass")
        }
        FloatingActionButton(
            onClick = onSuperLike,
            containerColor = Color(0xFF2196F3), // Blue for Super Like
            contentColor = Color.White,
            modifier = Modifier.size(72.dp)
        ) {
            Icon(Icons.Default.Star, contentDescription = "Super Like", modifier = Modifier.size(36.dp))
        }
        FloatingActionButton(
            onClick = onLike,
            containerColor = Color.White,
            contentColor = Color(0xFFE91E63), // Accent Pink for Like
            modifier = Modifier.size(56.dp),
            shape = CircleShape
        ) {
            Icon(Icons.Default.Favorite, contentDescription = "Like")
        }
    }
}

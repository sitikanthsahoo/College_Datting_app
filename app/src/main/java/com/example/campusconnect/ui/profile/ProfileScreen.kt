package com.example.campusconnect.ui.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.campusconnect.data.DummyData
import com.example.campusconnect.data.User
import com.example.campusconnect.ui.Screen

@Composable
fun ProfileScreen(navController: NavController) {
    val user = DummyData.currentUser
    val darkPurple = Color(0xFF1A001A)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(darkPurple)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ViewProfile(user = user, navController = navController)
        }
    }
}

@Composable
fun ViewProfile(user: User, navController: NavController) {
    val allPhotos = listOf(user.profilePic) + user.additionalPhotos
    val accentPink = Color(0xFFE91E63)
    val lightPurple = Color(0xFF3C1F3C)

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Image(
            painter = painterResource(id = user.profilePic),
            contentDescription = "Profile Photo",
            modifier = Modifier
                .size(150.dp)
                .clip(CircleShape)
                .background(Color.Gray),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(user.name, color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Text(user.course, color = Color.Gray, fontSize = 18.sp)
        Spacer(modifier = Modifier.height(24.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("1.2K", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("Likes", color = Color.Gray, fontSize = 16.sp)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("58", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("Matches", color = Color.Gray, fontSize = 16.sp)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { navController.navigate(Screen.Subscription.route) },
            colors = ButtonDefaults.buttonColors(containerColor = accentPink),
            modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth()
        ) {
            Icon(Icons.Default.Star, contentDescription = "Go Premium", tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Go Premium", color = Color.White, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { navController.navigate("send_feedback") },
            colors = ButtonDefaults.buttonColors(containerColor = lightPurple),
            modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth()
        ) {
            Icon(Icons.Default.Send, contentDescription = "Send Feedback", tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Send Feedback", color = Color.White, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(24.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.height(300.dp), // Constrain height for the grid
            contentPadding = PaddingValues(8.dp)
        ) {
            items(allPhotos) { photoResId ->
                Image(
                    painter = painterResource(id = photoResId),
                    contentDescription = "User Photo",
                    modifier = Modifier
                        .padding(4.dp)
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}

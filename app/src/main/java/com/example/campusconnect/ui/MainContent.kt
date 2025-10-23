package com.example.campusconnect.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.campusconnect.ui.feedback.SendFeedbackScreen
import com.example.campusconnect.ui.likes.LikesScreen
import com.example.campusconnect.ui.match.MatchScreen
import com.example.campusconnect.ui.messages.ChatScreen
import com.example.campusconnect.ui.messages.MessagesScreen
import com.example.campusconnect.ui.messages.NewChatScreen
import com.example.campusconnect.ui.profile.*

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Likes : Screen("likes", "Likes", Icons.Default.FavoriteBorder)
    object Messages : Screen("messages", "Messages", Icons.Default.MailOutline)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
    object NewChat : Screen("new_chat", "New Chat", Icons.Default.Add)
    object Notifications : Screen("notifications", "Notifications", Icons.Default.Notifications)
    object Subscription : Screen("subscription", "Subscription", Icons.Default.Star)
    object SendFeedback : Screen("send_feedback", "Send Feedback", Icons.Default.Send)
    object CreateProfile : Screen("create_profile", "Create Profile", Icons.Default.Person)
    object SetPreferences : Screen("set_preferences", "Set Preferences", Icons.Default.Settings)
    object Settings : Screen("settings", "Settings", Icons.Default.Settings)

}

val bottomNavItems = listOf(
    Screen.Home,
    Screen.Likes,
    Screen.Messages,
    Screen.Profile
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainContent() {
    val navController = rememberNavController()
    var isSearchActive by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf(TextFieldValue("")) }

    val darkPurple = Color(0xFF1A001A)
    val accentPink = Color(0xFFE91E63)
    val navBarColor = Color(0xFF250A25)

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val currentRoute = currentDestination?.route

    val topBarTitle = when (currentRoute) {
        Screen.Home.route -> "Campus Connect"
        Screen.Likes.route -> "Likes"
        Screen.Messages.route -> "Messages"
        Screen.Profile.route -> "Profile"
        else -> ""
    }
    
    val shouldShowBars = currentRoute != Screen.NewChat.route &&
                         currentRoute != Screen.Subscription.route &&
                         currentRoute?.startsWith("chat") != true &&
                         currentRoute != Screen.SendFeedback.route &&
                         currentRoute != Screen.CreateProfile.route &&
                         currentRoute != Screen.SetPreferences.route &&
                         currentRoute != Screen.Settings.route

    Scaffold(
        containerColor = darkPurple,
        topBar = {
            if (shouldShowBars) {
                TopAppBar(
                    title = {
                        if (isSearchActive) {
                            TextField(
                                value = searchQuery,
                                onValueChange = { searchQuery = it },
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = { Text("Search...", color = Color.Gray) },
                                singleLine = true,
                                colors = TextFieldDefaults.colors(
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    cursorColor = accentPink,
                                    focusedContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent,
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent,
                                    disabledIndicatorColor = Color.Transparent,
                                    errorIndicatorColor = Color.Transparent
                                )
                            )
                        } else {
                            Text(topBarTitle, color = Color.White)
                        }
                    },
                    navigationIcon = {
                        if (!isSearchActive && currentRoute == Screen.Home.route) {
                            IconButton(onClick = {}) { Icon(Icons.Default.Favorite, contentDescription = "Logo", tint = accentPink) }
                        } else if (isSearchActive) {
                            Icon(Icons.Default.Search, contentDescription = "Search Icon", modifier = Modifier.padding(start = 16.dp), tint = Color.White)
                        }
                    },
                    actions = {
                        if (isSearchActive) {
                            IconButton(onClick = { 
                                isSearchActive = false 
                                searchQuery = TextFieldValue("")
                            }) {
                                Icon(Icons.Default.Close, contentDescription = "Close Search", tint = Color.White)
                            }
                        } else {
                            when (currentRoute) {
                                Screen.Home.route -> IconButton(onClick = { navController.navigate(Screen.Notifications.route) }) {
                                    Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = Color.White)
                                }
                                Screen.Messages.route -> {
                                    IconButton(onClick = { isSearchActive = true }) {
                                        Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.White)
                                    }
                                    IconButton(onClick = { navController.navigate(Screen.NewChat.route) }) {
                                        Icon(Icons.Default.Add, contentDescription = "Add Chat", tint = Color.White)
                                    }
                                }
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = darkPurple)
                )
            }
        },
        bottomBar = {
            if (shouldShowBars) {
                NavigationBar(
                    modifier = Modifier
                        .padding(horizontal = 16.dp, vertical = 8.dp) // Adjusted vertical padding
                        .clip(RoundedCornerShape(50.dp)),
                    containerColor = navBarColor,
                    tonalElevation = 0.dp
                ) {
                    bottomNavItems.forEach { screen ->
                        NavigationBarItem(
                            selected = currentDestination?.hierarchy?.any { dest -> dest.route == screen.route } == true,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(screen.icon, contentDescription = screen.label) },
                            label = { Text(screen.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = accentPink,
                                unselectedIconColor = Color.White,
                                selectedTextColor = accentPink,
                                unselectedTextColor = Color.White,
                                indicatorColor = navBarColor
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.CreateProfile.route, // Changed start destination
            modifier = Modifier.padding(innerPadding).fillMaxSize()
        ) {
            val animSpec = tween<IntOffset>(durationMillis = 300)

            composable(Screen.CreateProfile.route) { CreateProfileScreen(navController) }
            composable(Screen.SetPreferences.route) { SetPreferencesScreen(navController) }
            composable(Screen.Settings.route) { SettingsScreen() }

            composable(Screen.Home.route) { MatchScreen(navController) }
            composable(
                Screen.Likes.route, 
                enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }, animationSpec = animSpec) },
                exitTransition = { slideOutHorizontally(targetOffsetX = { -1000 }, animationSpec = animSpec) } 
            ) { 
                LikesScreen() 
            }
            composable(
                Screen.Messages.route, 
                 enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }, animationSpec = animSpec) },
                exitTransition = { slideOutHorizontally(targetOffsetX = { -1000 }, animationSpec = animSpec) } 
            ) { MessagesScreen(navController, searchQuery.text) } // Pass search query
            composable(
                Screen.Profile.route, 
                enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }, animationSpec = animSpec) },
                exitTransition = { slideOutHorizontally(targetOffsetX = { -1000 }, animationSpec = animSpec) } 
            ) { ProfileScreen(navController) }
            composable(
                Screen.NewChat.route, 
                enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }, animationSpec = animSpec) },
                exitTransition = { slideOutHorizontally(targetOffsetX = { 1000 }, animationSpec = animSpec) }
            ) { NewChatScreen(navController) }
            composable(
                Screen.Notifications.route, 
                enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }, animationSpec = animSpec) },
                exitTransition = { slideOutHorizontally(targetOffsetX = { 1000 }, animationSpec = animSpec) }
            ) { NotificationsScreen(navController) }
            composable(
                Screen.Subscription.route, 
                enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }, animationSpec = animSpec) },
                exitTransition = { slideOutHorizontally(targetOffsetX = { 1000 }, animationSpec = animSpec) }
            ) { SubscriptionScreen(navController) }
            composable(
                "chat/{userId}",
                enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }, animationSpec = animSpec) },
                exitTransition = { slideOutHorizontally(targetOffsetX = { 1000 }, animationSpec = animSpec) }
            ) { backStackEntry ->
                val userId = backStackEntry.arguments?.getString("userId")
                ChatScreen(navController, userId)
            }
            composable(
                Screen.SendFeedback.route, 
                enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }, animationSpec = animSpec) },
                exitTransition = { slideOutHorizontally(targetOffsetX = { 1000 }, animationSpec = animSpec) }
            ) { SendFeedbackScreen(navController) }
        }
    }
}

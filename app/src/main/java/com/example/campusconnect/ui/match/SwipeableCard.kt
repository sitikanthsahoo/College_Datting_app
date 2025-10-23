package com.example.campusconnect.ui.match

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.IntOffset
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlin.math.roundToInt

enum class SwipeDirection {
    LEFT, RIGHT
}

@Composable
fun SwipeableCard(
    onSwiped: (direction: SwipeDirection) -> Unit,
    swipeTrigger: Channel<SwipeDirection>,
    content: @Composable () -> Unit
) {
    var offsetX by remember { mutableStateOf(0f) }
    var offsetY by remember { mutableStateOf(0f) }

    LaunchedEffect(swipeTrigger) {
        swipeTrigger.receiveAsFlow().collect { direction ->
            offsetX = when (direction) {
                SwipeDirection.RIGHT -> 1000f // Trigger swipe right
                SwipeDirection.LEFT -> -1000f // Trigger swipe left
            }
        }
    }

    val animatedOffsetX by animateFloatAsState(
        targetValue = offsetX,
        animationSpec = tween(durationMillis = 400),
        finishedListener = { finalValue ->
            // Check if the animation finished in a "swiped" state
            if (finalValue >= 1000f) onSwiped(SwipeDirection.RIGHT)
            if (finalValue <= -1000f) onSwiped(SwipeDirection.LEFT)
        }
    )

    Box(
        modifier = Modifier
            .offset { IntOffset(animatedOffsetX.roundToInt(), offsetY.roundToInt()) }
            .fillMaxSize()
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragEnd = {
                        val targetX = when {
                            offsetX > 300 -> 1000f   // Swipe Right
                            offsetX < -300 -> -1000f // Swipe Left
                            else -> 0f
                        }
                        offsetX = targetX
                        if (targetX == 0f) {
                            offsetY = 0f
                        }
                    },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        offsetX += dragAmount.x
                        offsetY += dragAmount.y
                    }
                )
            }
            .graphicsLayer(
                rotationZ = (offsetX / 60).coerceIn(-15f, 15f) // Tilt effect
            )
    ) {
        content()
    }
}

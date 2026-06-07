package com.srgian.app.ui.features.feed

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.rememberAsyncImagePainter
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun StoryViewer(
    stories: List<Story>,
    initialPage: Int,
    onDismissRequest: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            dismissOnBackPress = true,
            dismissOnClickOutside = false
        )
    ) {
        val pagerState = rememberPagerState(initialPage = initialPage, pageCount = { stories.size })
        val coroutineScope = rememberCoroutineScope()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
        ) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { page ->
                val story = stories[page]
                val isCurrentPage = pagerState.currentPage == page
                
                // Story Content
                StoryPage(
                    story = story,
                    isCurrentPage = isCurrentPage,
                    onNext = {
                        if (page < stories.size - 1) {
                            coroutineScope.launch { pagerState.animateScrollToPage(page + 1) }
                        } else {
                            onDismissRequest()
                        }
                    },
                    onPrev = {
                        if (page > 0) {
                            coroutineScope.launch { pagerState.animateScrollToPage(page - 1) }
                        }
                    },
                    onDismiss = onDismissRequest
                )
            }
        }
    }
}

@Composable
fun StoryPage(
    story: Story,
    isCurrentPage: Boolean,
    onNext: () -> Unit,
    onPrev: () -> Unit,
    onDismiss: () -> Unit
) {
    var isPaused by remember { mutableStateOf(false) }
    val progress = remember { Animatable(0f) }
    
    LaunchedEffect(isCurrentPage, isPaused) {
        if (isCurrentPage) {
            if (!isPaused) {
                progress.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(
                        durationMillis = (5000 * (1f - progress.value)).toInt(),
                        easing = LinearEasing
                    )
                )
                if (progress.value >= 1f) {
                    onNext()
                }
            } else {
                progress.stop()
            }
        } else {
            progress.snapTo(0f)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        isPaused = true
                        val pressStartTime = System.currentTimeMillis()
                        try {
                            awaitRelease()
                            val isTap = System.currentTimeMillis() - pressStartTime < 200
                            if (isTap) {
                                val tapPosition = it.x
                                if (tapPosition < size.width * 0.3f) {
                                    onPrev()
                                } else {
                                    onNext()
                                }
                            }
                        } finally {
                            isPaused = false
                        }
                    }
                )
            }
    ) {
        // Here we just use the profile image as the full screen "story" image.
        Image(
            painter = rememberAsyncImagePainter(story.imageUrl),
            contentDescription = "Story from ${story.name}",
            contentScale = ContentScale.Crop, // To emulate filling the screen like Instagram
            modifier = Modifier.fillMaxSize()
        )

        // Overlay gradients or dimming could go here if needed to make text readable
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(
                    brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                        colors = listOf(Color.Black.copy(alpha = 0.5f), Color.Transparent)
                    )
                )
                .align(Alignment.TopCenter)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 16.dp)
        ) {
            // Progress Bar
            LinearProgressIndicator(
                progress = { progress.value },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
                    .height(2.dp)
                    .clip(RoundedCornerShape(1.dp)),
                color = Color.White,
                trackColor = Color.White.copy(alpha = 0.3f),
            )

            // Header profile and name
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = rememberAsyncImagePainter(story.imageUrl),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = story.name,
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.weight(1f))
                IconButton(onClick = onDismiss, modifier = Modifier.size(36.dp)) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = Color.White
                    )
                }
            }
        }
    }
}

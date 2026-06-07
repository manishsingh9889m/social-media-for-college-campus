package com.srgian.app.ui.features.feed

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.foundation.clickable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter

@Composable
fun StoryRow(modifier: Modifier = Modifier) {
    val stories = listOf(
        Story("Your Story", "https://i.pravatar.cc/150?u=me", true),
        Story("Computer Sc.", "https://i.pravatar.cc/150?u=cs", false),
        Story("Dr. Smith", "https://i.pravatar.cc/150?u=2", false),
        Story("Cultural Club", "https://i.pravatar.cc/150?u=club", false),
        Story("Sports", "https://i.pravatar.cc/150?u=sports", false)
    )

    var clickedStoryIndex by remember { mutableStateOf<Int?>(null) }

    LazyRow(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(stories.size) { index ->
            StoryItem(
                story = stories[index],
                onClick = { clickedStoryIndex = index }
            )
        }
    }

    clickedStoryIndex?.let { index ->
        StoryViewer(
            stories = stories,
            initialPage = index,
            onDismissRequest = { clickedStoryIndex = null }
        )
    }
}

data class Story(val name: String, val imageUrl: String, val isUser: Boolean)

@Composable
fun StoryItem(story: Story, onClick: () -> Unit = {}) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(72.dp)
            .clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .size(68.dp)
                .clip(CircleShape)
                .background(
                    if (!story.isUser) Brush.linearGradient(
                        colors = listOf(Color(0xFF833AB4), Color(0xFFF56040), Color(0xFFFFD54F))
                    ) else Brush.linearGradient(listOf(Color.Transparent, Color.Transparent))
                )
                .padding(3.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.background)
                .padding(2.dp)
        ) {
            Image(
                painter = rememberAsyncImagePainter(story.imageUrl),
                contentDescription = "Story from ${story.name}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = story.name,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

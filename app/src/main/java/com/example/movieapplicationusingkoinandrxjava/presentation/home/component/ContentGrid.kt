// app/src/main/java/com/example/movieapplicationusingkoinandrxjava/presentation/home/component/ContentGrid.kt
package com.example.movieapplicationusingkoinandrxjava.presentation.home.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.movieapplicationusingkoinandrxjava.data.model.WatchContent
@Composable
fun ContentGrid(
    contents: List<WatchContent>,
    onItemClick: (id: String, isMovie: Boolean) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(contents) { content ->
            WatchContentCard(
                content = content,
                onClick = {
                    content.id?.toString()?.let { id ->
                        onItemClick(id, content.isMovie)
                    }
                }
            )
        }
    }
}

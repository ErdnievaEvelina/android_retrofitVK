package com.example.android_retrofit.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.android_retrofit.data.model.AppDetail


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppDetailScreen(
    viewModel: AppDetailsViewModel,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsState()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("App Details") },
                navigationIcon = {
                    IconButton(onClick = onBackPressed) {
                        Icon(Icons.AutoMirrored.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    when (state){
                        is AppDetailsState.Content -> {
                            val appDetails = (state as AppDetailsState.Content).appDetails
                            IconButton(onClick = { viewModel.toggleWishlist() }){
                                Icon(
                                    imageVector = if (appDetails.isInWishlist) {
                                        Icons.Filled.Favorite  // заполненное сердце
                                    } else {
                                        Icons.Outlined.FavoriteBorder // пустое сердце
                                    },
                                    contentDescription = if (appDetails.isInWishlist) {
                                        "Remove from wishlist"
                                    } else {
                                        "Add to wishlist"
                                    },
                                    tint = if (appDetails.isInWishlist) Color.Red else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                        else->{
                            IconButton(onClick = {}) {
                                Icon(Icons.Outlined.Favorite, contentDescription = null)
                            }

                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when(state) {
                is AppDetailsState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is AppDetailsState.Error -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Error loading app details",
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(16.dp)
                        )
                        Button(onClick = { viewModel.toggleWishlist() }) {  // Re-загрузка
                            Text("Retry")
                        }
                    }
                }
                is AppDetailsState.Content -> {
                    val contentState = state as AppDetailsState.Content
                    AppDetailsContent(
                        appDetails = contentState.appDetails,
                        descriptionCollapsed = contentState.descriptionCollapsed,
                        onToggleDescription = { viewModel.toggleDescription() }
                    )
                }
            }
        }
    }
}

@Composable
fun AppDetailsContent(
    appDetails: AppDetail,
    descriptionCollapsed: Boolean,
    onToggleDescription: () -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            AsyncImage(
                model = appDetails.iconUrl,
                contentDescription = appDetails.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp),
                contentScale = ContentScale.Crop
            )
        }

        item {
            Text(
                text = appDetails.name,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            appDetails.category?.let {
                Text(
                    text = it,
                    color = Color.Gray,
                    fontSize = 16.sp
                )
            }
        }

        if (true) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Rating: ", fontWeight = FontWeight.Medium)
                            Text("${appDetails.ageRating}", fontWeight = FontWeight.Bold)
                        }

                    }
                }
            }
        }

        item {
            Text(
                text = "Description",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Column {
                appDetails.description?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodyLarge,
                        maxLines = if (descriptionCollapsed) 3 else Int.MAX_VALUE,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                appDetails.description?.length?.let {
                    if (it > 150) {
                        TextButton(onClick = onToggleDescription) {
                            Text(if (descriptionCollapsed) "Show more" else "Show less")
                        }
                    }
                }
            }
        }
    }
}
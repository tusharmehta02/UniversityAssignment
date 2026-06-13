package com.abhi.universityassignment.feature.listing

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tushar.universityassignment.domain.model.University
import com.abhi.universityassignment.feature.listing.components.FullScreenError
import com.abhi.universityassignment.feature.listing.components.FullScreenLoading
import com.abhi.universityassignment.feature.listing.components.OfflineBanner
import com.abhi.universityassignment.feature.listing.components.UniversityListItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListingScreen(
    viewModel: ListingViewModel,
    onUniversityClick: (University) -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(viewModel) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is ListingEffect.ShowError -> snackbarHostState.showSnackbar(effect.message)
            }
        }
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Universities - UAE") },
                actions = {
                    IconButton(onClick = { viewModel.handleIntent(ListingIntent.Refresh) }) {
                        Icon(imageVector = Icons.Filled.Refresh, contentDescription = "Refresh")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                state.isLoading && state.isEmpty -> FullScreenLoading(Modifier.fillMaxSize())

                state.error != null && state.isEmpty -> FullScreenError(
                    message = state.error.orEmpty(),
                    onRetry = { viewModel.handleIntent(ListingIntent.Refresh) },
                    modifier = Modifier.fillMaxSize()
                )

                else -> Column(modifier = Modifier.fillMaxSize()) {
                    if (state.isOffline) {
                        OfflineBanner()
                    }
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(state.universities, key = { it.name + it.alphaTwoCode }) { university ->
                            UniversityListItem(
                                university = university,
                                onClick = { onUniversityClick(university) }
                            )
                        }
                    }
                }
            }
        }
    }
}

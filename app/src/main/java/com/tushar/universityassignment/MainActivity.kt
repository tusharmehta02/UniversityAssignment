package com.tushar.universityassignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.abhi.universityassignment.feature.details.DetailsActivity
import com.abhi.universityassignment.feature.listing.ListingIntent
import com.abhi.universityassignment.feature.listing.ListingScreen
import com.abhi.universityassignment.feature.listing.ListingViewModel
import com.tushar.universityassignment.ui.theme.UniversityAssignmentTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val listingViewModel: ListingViewModel by viewModels()

    private val detailsLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == DetailsActivity.RESULT_REFRESH) {
            listingViewModel.handleIntent(ListingIntent.Refresh)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UniversityAssignmentTheme {
                ListingScreen(
                    viewModel = listingViewModel,
                    onUniversityClick = { university ->
                        detailsLauncher.launch(DetailsActivity.newIntent(this, university))
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

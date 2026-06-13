package com.abhi.universityassignment.feature.listing

import com.tushar.universityassignment.domain.model.University

data class ListingState(
    val isLoading: Boolean = false,
    val universities: List<University> = emptyList(),
    val error: String? = null,
    val isOffline: Boolean = false
) {
    val isEmpty: Boolean get() = universities.isEmpty()
}

sealed interface ListingIntent {
    /** Initial load, triggered once when the screen is first shown. */
    data object LoadUniversities : ListingIntent

    /** Pull-to-refresh / retry / "Refresh" action coming back from the Details screen. */
    data object Refresh : ListingIntent
}

sealed interface ListingEffect {
    data class ShowError(val message: String) : ListingEffect
}

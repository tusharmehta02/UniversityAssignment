package com.abhi.universityassignment.feature.details

import com.tushar.universityassignment.domain.model.University

data class DetailsState(
    val university: University? = null
)

sealed interface DetailsIntent {
    data class LoadUniversity(val university: University) : DetailsIntent
}

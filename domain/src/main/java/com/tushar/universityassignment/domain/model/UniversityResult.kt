package com.tushar.universityassignment.domain.model

sealed interface UniversityResult {

    data class Success(val universities: List<University>) : UniversityResult

    data class Error(
        val message: String,
        val cachedUniversities: List<University>?
    ) : UniversityResult
}

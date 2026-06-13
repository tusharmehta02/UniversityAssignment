package com.tushar.universityassignment.domain.repository

import com.tushar.universityassignment.domain.model.UniversityResult

interface UniversityRepository {

    suspend fun getUniversities(forceRefresh: Boolean): UniversityResult
}

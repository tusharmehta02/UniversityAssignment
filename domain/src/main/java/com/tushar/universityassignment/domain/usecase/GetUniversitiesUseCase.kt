package com.tushar.universityassignment.domain.usecase

import com.tushar.universityassignment.domain.model.UniversityResult
import com.tushar.universityassignment.domain.repository.UniversityRepository
import javax.inject.Inject

class GetUniversitiesUseCase @Inject constructor(
    private val repository: UniversityRepository
) {
    suspend operator fun invoke(forceRefresh: Boolean = false): UniversityResult =
        repository.getUniversities(forceRefresh)
}

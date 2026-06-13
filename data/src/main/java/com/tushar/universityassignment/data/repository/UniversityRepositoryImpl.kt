package com.tushar.universityassignment.data.repository

import com.tushar.universityassignment.data.mapper.toDomain
import com.tushar.universityassignment.data.mapper.toEntity
import com.tushar.universityassignment.domain.model.UniversityResult
import com.tushar.universityassignment.domain.repository.UniversityRepository
import com.tushar.universityassignment.data.local.UniversityDao
import com.tushar.universityassignment.data.remote.UniversityApiService
import java.io.IOException
import javax.inject.Inject

class UniversityRepositoryImpl @Inject constructor(
    private val apiService: UniversityApiService,
    private val dao: UniversityDao
) : UniversityRepository {

    override suspend fun getUniversities(forceRefresh: Boolean): UniversityResult {
        return try {
            val response = apiService.getUniversities(UniversityApiService.Companion.DEFAULT_COUNTRY)
            val entities = response.map { it.toEntity() }
            dao.replaceAll(entities)
            UniversityResult.Success(entities.map { it.toDomain() })
        } catch (e: Exception) {
            val cached = dao.getAll().map { it.toDomain() }
            UniversityResult.Error(
                message = e.toUserMessage(),
                cachedUniversities = cached.ifEmpty { null }
            )
        }
    }

    private fun Exception.toUserMessage(): String = when (this) {
        is IOException -> "No internet connection."
        else -> message ?: "Something went wrong."
    }
}

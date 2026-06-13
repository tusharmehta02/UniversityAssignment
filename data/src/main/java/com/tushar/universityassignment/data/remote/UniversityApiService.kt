package com.tushar.universityassignment.data.remote

import com.tushar.universityassignment.data.remote.dto.UniversityDto
import retrofit2.http.GET
import retrofit2.http.Query

interface UniversityApiService {

    @GET("search")
    suspend fun getUniversities(@Query("country") country: String): List<UniversityDto>

    companion object {
        const val BASE_URL = "http://universities.hipolabs.com/"
        const val DEFAULT_COUNTRY = "United Arab Emirates"
    }
}

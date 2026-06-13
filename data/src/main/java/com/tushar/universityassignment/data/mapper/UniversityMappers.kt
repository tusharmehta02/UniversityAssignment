package com.tushar.universityassignment.data.mapper

import com.tushar.universityassignment.domain.model.University
import com.tushar.universityassignment.data.local.UniversityEntity
import com.tushar.universityassignment.data.remote.dto.UniversityDto
import kotlin.text.orEmpty

fun UniversityDto.toEntity(): UniversityEntity = UniversityEntity(
    name = name.orEmpty(),
    country = country.orEmpty(),
    alphaTwoCode = alphaTwoCode.orEmpty(),
    stateProvince = stateProvince,
    domains = domains.orEmpty(),
    webPages = webPages.orEmpty()
)

fun UniversityEntity.toDomain(): University = University(
    name = name,
    country = country,
    alphaTwoCode = alphaTwoCode,
    stateProvince = stateProvince,
    domains = domains,
    webPages = webPages
)

package com.abhi.universityassignment.feature.listing

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tushar.universityassignment.domain.model.UniversityResult
import com.tushar.universityassignment.domain.usecase.GetUniversitiesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ListingViewModel @Inject constructor(
    private val getUniversitiesUseCase: GetUniversitiesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ListingState(isLoading = true))
    val state: StateFlow<ListingState> = _state.asStateFlow()

    private val _effect = Channel<ListingEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    init {
        handleIntent(ListingIntent.LoadUniversities)
    }

    fun handleIntent(intent: ListingIntent) {
        when (intent) {
            is ListingIntent.LoadUniversities -> loadUniversities(forceRefresh = false)
            is ListingIntent.Refresh -> loadUniversities(forceRefresh = true)
        }
    }

    private fun loadUniversities(forceRefresh: Boolean) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }

            when (val result = getUniversitiesUseCase(forceRefresh)) {
                is UniversityResult.Success -> _state.update {
                    it.copy(
                        isLoading = false,
                        universities = result.universities,
                        error = null,
                        isOffline = false
                    )
                }

                is UniversityResult.Error -> {
                    val cached = result.cachedUniversities
                    _state.update {
                        if (cached != null) {
                            it.copy(isLoading = false, universities = cached, isOffline = true, error = null)
                        } else {
                            it.copy(isLoading = false, error = result.message, isOffline = false)
                        }
                    }
                    _effect.send(ListingEffect.ShowError(result.message))
                }
            }
        }
    }
}

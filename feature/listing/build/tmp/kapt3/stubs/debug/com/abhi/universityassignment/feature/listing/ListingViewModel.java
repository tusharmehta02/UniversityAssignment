package com.abhi.universityassignment.feature.listing;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001a"}, d2 = {"Lcom/abhi/universityassignment/feature/listing/ListingViewModel;", "Landroidx/lifecycle/ViewModel;", "getUniversitiesUseCase", "Lcom/tushar/universityassignment/domain/usecase/GetUniversitiesUseCase;", "(Lcom/tushar/universityassignment/domain/usecase/GetUniversitiesUseCase;)V", "_effect", "Lkotlinx/coroutines/channels/Channel;", "Lcom/abhi/universityassignment/feature/listing/ListingEffect;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/abhi/universityassignment/feature/listing/ListingState;", "effect", "Lkotlinx/coroutines/flow/Flow;", "getEffect", "()Lkotlinx/coroutines/flow/Flow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "handleIntent", "", "intent", "Lcom/abhi/universityassignment/feature/listing/ListingIntent;", "loadUniversities", "forceRefresh", "", "listing_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ListingViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.tushar.universityassignment.domain.usecase.GetUniversitiesUseCase getUniversitiesUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.abhi.universityassignment.feature.listing.ListingState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.abhi.universityassignment.feature.listing.ListingState> state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.channels.Channel<com.abhi.universityassignment.feature.listing.ListingEffect> _effect = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<com.abhi.universityassignment.feature.listing.ListingEffect> effect = null;
    
    @javax.inject.Inject()
    public ListingViewModel(@org.jetbrains.annotations.NotNull()
    com.tushar.universityassignment.domain.usecase.GetUniversitiesUseCase getUniversitiesUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.abhi.universityassignment.feature.listing.ListingState> getState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.abhi.universityassignment.feature.listing.ListingEffect> getEffect() {
        return null;
    }
    
    public final void handleIntent(@org.jetbrains.annotations.NotNull()
    com.abhi.universityassignment.feature.listing.ListingIntent intent) {
    }
    
    private final void loadUniversities(boolean forceRefresh) {
    }
}
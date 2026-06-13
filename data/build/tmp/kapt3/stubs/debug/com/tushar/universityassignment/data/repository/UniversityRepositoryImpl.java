package com.tushar.universityassignment.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r*\u00060\u000ej\u0002`\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lcom/tushar/universityassignment/data/repository/UniversityRepositoryImpl;", "Lcom/tushar/universityassignment/domain/repository/UniversityRepository;", "apiService", "Lcom/tushar/universityassignment/data/remote/UniversityApiService;", "dao", "Lcom/tushar/universityassignment/data/local/UniversityDao;", "(Lcom/tushar/universityassignment/data/remote/UniversityApiService;Lcom/tushar/universityassignment/data/local/UniversityDao;)V", "getUniversities", "Lcom/tushar/universityassignment/domain/model/UniversityResult;", "forceRefresh", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toUserMessage", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "data_debug"})
public final class UniversityRepositoryImpl implements com.tushar.universityassignment.domain.repository.UniversityRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.tushar.universityassignment.data.remote.UniversityApiService apiService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tushar.universityassignment.data.local.UniversityDao dao = null;
    
    @javax.inject.Inject()
    public UniversityRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.tushar.universityassignment.data.remote.UniversityApiService apiService, @org.jetbrains.annotations.NotNull()
    com.tushar.universityassignment.data.local.UniversityDao dao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getUniversities(boolean forceRefresh, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.tushar.universityassignment.domain.model.UniversityResult> $completion) {
        return null;
    }
    
    private final java.lang.String toUserMessage(java.lang.Exception $this$toUserMessage) {
        return null;
    }
}
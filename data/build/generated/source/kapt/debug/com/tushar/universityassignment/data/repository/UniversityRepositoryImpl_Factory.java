package com.tushar.universityassignment.data.repository;

import com.tushar.universityassignment.data.local.UniversityDao;
import com.tushar.universityassignment.data.remote.UniversityApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class UniversityRepositoryImpl_Factory implements Factory<UniversityRepositoryImpl> {
  private final Provider<UniversityApiService> apiServiceProvider;

  private final Provider<UniversityDao> daoProvider;

  public UniversityRepositoryImpl_Factory(Provider<UniversityApiService> apiServiceProvider,
      Provider<UniversityDao> daoProvider) {
    this.apiServiceProvider = apiServiceProvider;
    this.daoProvider = daoProvider;
  }

  @Override
  public UniversityRepositoryImpl get() {
    return newInstance(apiServiceProvider.get(), daoProvider.get());
  }

  public static UniversityRepositoryImpl_Factory create(
      Provider<UniversityApiService> apiServiceProvider, Provider<UniversityDao> daoProvider) {
    return new UniversityRepositoryImpl_Factory(apiServiceProvider, daoProvider);
  }

  public static UniversityRepositoryImpl newInstance(UniversityApiService apiService,
      UniversityDao dao) {
    return new UniversityRepositoryImpl(apiService, dao);
  }
}

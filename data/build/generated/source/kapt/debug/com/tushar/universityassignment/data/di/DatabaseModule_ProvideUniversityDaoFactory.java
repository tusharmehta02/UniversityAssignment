package com.tushar.universityassignment.data.di;

import com.tushar.universityassignment.data.local.AppDatabase;
import com.tushar.universityassignment.data.local.UniversityDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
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
public final class DatabaseModule_ProvideUniversityDaoFactory implements Factory<UniversityDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideUniversityDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public UniversityDao get() {
    return provideUniversityDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideUniversityDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideUniversityDaoFactory(databaseProvider);
  }

  public static UniversityDao provideUniversityDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideUniversityDao(database));
  }
}

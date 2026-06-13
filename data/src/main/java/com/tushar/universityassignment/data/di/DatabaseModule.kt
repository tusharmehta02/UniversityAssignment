package com.tushar.universityassignment.data.di

import android.content.Context
import androidx.room.Room
import com.tushar.universityassignment.data.local.AppDatabase
import com.tushar.universityassignment.data.local.UniversityDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, AppDatabase.Companion.DATABASE_NAME)
            .build()

    @Provides
    @Singleton
    fun provideUniversityDao(database: AppDatabase): UniversityDao = database.universityDao()
}

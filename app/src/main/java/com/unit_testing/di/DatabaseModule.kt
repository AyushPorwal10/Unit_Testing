package com.unit_testing.di

import android.content.Context
import androidx.room.Room
import com.unit_testing.db.FakerDB
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@InstallIn(SingletonComponent::class)
@Module
class DatabaseModule {


    @Provides
    @Singleton

    fun provideTestDb(@ApplicationContext context : Context) : FakerDB {
        return Room.databaseBuilder(context , FakerDB::class.java , "Faker_DB")
            .build()
    }
}
package com.swagatmali.cleanmvi.di

import com.swagatmali.cleanmvi.data.remote.StudentRemoteDataSource
import com.swagatmali.cleanmvi.data.remote.StudentRemoteDataSourceImpl
import com.swagatmali.cleanmvi.data.repository.StudentRepositoryImpl
import com.swagatmali.cleanmvi.domain.repository.StudentRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindStudentRepository(
        studentRepositoryImpl: StudentRepositoryImpl
    ): StudentRepository

    @Binds
    @Singleton
    abstract fun bindStudentRemoteSource(
        studentRemoteDataSourceImpl: StudentRemoteDataSourceImpl
    ): StudentRemoteDataSource

}
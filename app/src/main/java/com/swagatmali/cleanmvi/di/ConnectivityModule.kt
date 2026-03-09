package com.swagatmali.cleanmvi.di

import com.swagatmali.cleanmvi.util.NetworkConnectivityObserver
import com.swagatmali.cleanmvi.util.NetworkConnectivityObserverImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ConnectivityModule {

    @Binds
    @Singleton
    abstract fun bindNetworkConnectivityObserver(
        impl: NetworkConnectivityObserverImpl
    ): NetworkConnectivityObserver
}
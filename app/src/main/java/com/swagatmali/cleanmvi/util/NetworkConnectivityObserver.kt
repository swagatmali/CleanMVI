package com.swagatmali.cleanmvi.util

import kotlinx.coroutines.flow.Flow


/**
 * Abstraction for observing real-time network connectivity changes.
 *
 * Emits a new [ConnectivityStatus] whenever the device's network state changes.
 * The Flow is hot — it starts emitting as soon as it is collected.
 *
 * Consumers should collect this Flow in a lifecycle-aware scope
 * (e.g. [androidx.lifecycle.viewModelScope]) to avoid leaks.
 */
interface NetworkConnectivityObserver {
    /**
     * A [Flow] that emits the current [ConnectivityStatus] immediately on
     * collection and then re-emits on every subsequent network change.
     */
    fun observe(): Flow<ConnectivityStatus>

    /**
     * Returns the current connectivity status synchronously.
     * Useful for a one-shot check before making a network call.
     */
    fun isConnected(): Boolean
}
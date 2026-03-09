package com.swagatmali.cleanmvi.util


/**
 * Represents the current network connectivity state of the device.
 *
 * [Available]   — device has an active, validated internet connection.
 * [Unavailable] — device has no internet connection.
 * [Losing]      — connection is degrading (e.g. moving out of Wi-Fi range).
 *                 Treated as effectively offline — no network calls attempted.
 * [Lost]        — connection was lost after previously being available.
 */
enum class ConnectivityStatus {
    Available,
    Unavailable,
    Losing,
    Lost;

    /** Returns true only when the device has a confirmed internet connection. */
    val isConnected: Boolean get() = this == Available
}
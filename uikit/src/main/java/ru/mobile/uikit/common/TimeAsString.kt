package ru.mobile.uikit.common

import java.util.Locale

fun Int.formatAsTimer(): String {
    val safeTime = this.coerceAtLeast(0)
    val hours = safeTime / 3600
    val minutes = (safeTime % 3600) / 60
    val seconds = safeTime % 60

    return if (hours > 0){
        String.format(Locale.US, "%02d:%02d:%02d", hours, minutes, seconds)
    }
    else{
        String.format(Locale.US, "%02d:%02d", minutes, seconds)
    }
}

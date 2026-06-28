package com.example.aquaguard.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateTimeUtils {
    private val timeFormatter = SimpleDateFormat("hh:mm a", Locale.getDefault())
    private val dateFormatter = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

    fun formatTime(date: Date): String {
        return timeFormatter.format(date)
    }

    fun formatDate(date: Date): String {
        return dateFormatter.format(date)
    }
}

object WaterMath {
    fun calculateHydrationPercentage(currentMl: Int, targetMl: Int): Int {
        if (targetMl <= 0) return 0
        return ((currentMl.toFloat() / targetMl.toFloat()) * 100).toInt().coerceIn(0, 100)
    }

    fun ouncesToMl(ounces: Float): Int {
        return (ounces * 29.5735f).toInt()
    }

    fun mlToOunces(ml: Int): Float {
        return ml / 29.5735f
    }
}

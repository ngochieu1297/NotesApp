package com.example.notesapp.extension

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Long.convertToStringMonth(): String {
    val date = Date(this)
    return SimpleDateFormat("MMMM", Locale.getDefault())
        .format(date)
        .replaceFirstChar { it -> it.uppercase() }
}

fun Long.convertToStringYear(): String {
    val date = Date(this)
    return SimpleDateFormat("yyyy", Locale.getDefault())
        .format(date)
}

fun Long.convertToYearAndMonth(): String {
    val date = Date(this)
    return SimpleDateFormat("MM/yyyy", Locale.getDefault())
        .format(date)
}

fun Long.convertToStringDateTime(): String {
    val date = Date(this)
    return SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        .format(date)
}

fun Long.isSameYear(targetDate: Long): Boolean {
    return this.convertToStringYear() == targetDate.convertToStringYear()
}

fun Long.isSameMonth(targetDate: Long): Boolean {
    return this.convertToStringMonth() == targetDate.convertToStringMonth()
}

fun Long.isSameYearAndMonth(targetDate: Long): Boolean {
    return this.convertToYearAndMonth() == targetDate.convertToYearAndMonth()
}

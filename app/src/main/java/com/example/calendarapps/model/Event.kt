package com.example.calendarapps.model

import java.io.Serializable
import java.util.Date

data class Event(
    val id: String = "",
    val title: String = "",
    val dateTime: Date = Date(),
    val reminderMinutes: Int = 15 // 提前提醒分钟数，默认15
) : Serializable
package com.example.calendarapps.util

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.widget.Toast
import com.example.calendarapps.model.Event
import java.text.SimpleDateFormat
import java.util.*

object CalendarUtils {
    // 生成唯一ID
    fun generateEventId(): String = UUID.randomUUID().toString()

    // 日期格式化
    fun formatDateTime(date: Date): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
        return sdf.format(date)
    }

    // 设置日程提醒
    fun setReminder(context: Context, event: Event) {
        val reminderTime = Calendar.getInstance().apply {
            time = event.dateTime
            add(Calendar.MINUTE, -event.reminderMinutes)
        }

        val intent = Intent(context, NotificationReceiver::class.java).apply {
            putExtra("eventTitle", event.title)
            putExtra("eventTime", formatDateTime(event.dateTime))
            action = event.id
        }

        val pendingIntentFlags = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        } else {
            PendingIntent.FLAG_UPDATE_CURRENT
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            event.id.hashCode(),
            intent,
            pendingIntentFlags
        )

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            reminderTime.timeInMillis,
            pendingIntent
        )
        Toast.makeText(context, "提醒已设置：${formatDateTime(reminderTime.time)}", Toast.LENGTH_SHORT).show()
    }

    // 取消提醒
    fun cancelReminder(context: Context, event: Event) {
        val intent = Intent(context, NotificationReceiver::class.java).apply {
            action = event.id
        }
        val pendingIntentFlags = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        } else {
            PendingIntent.FLAG_UPDATE_CURRENT
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            event.id.hashCode(),
            intent,
            pendingIntentFlags
        )
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        alarmManager.cancel(pendingIntent)
    }
}
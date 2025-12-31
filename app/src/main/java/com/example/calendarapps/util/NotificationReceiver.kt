package com.example.calendarapps.util

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import com.example.calendarapps.R

class NotificationReceiver : BroadcastReceiver() {
    private val CHANNEL_ID = "CALENDAR_APP_REMINDER"
    private val NOTIFICATION_ID = 1001

    override fun onReceive(context: Context?, intent: Intent?) {
        context ?: return
        intent ?: return

        val title = intent.getStringExtra("eventTitle") ?: "日程提醒"
        val time = intent.getStringExtra("eventTime") ?: ""

        // 创建通知渠道（Android O+）
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "日程提醒",
                NotificationManager.IMPORTANCE_HIGH
            )
            val manager = context.getSystemService(NotificationManager::class.java)
            manager?.createNotificationChannel(channel)
        }

        // 构建通知
        val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification.Builder(context, CHANNEL_ID)
        } else {
            @Suppress("DEPRECATION")
            Notification.Builder(context)
        }

        val notification = builder
            .setContentTitle("日程提醒")
            .setContentText("$title - $time")
            .setSmallIcon(R.mipmap.ic_launcher)
            .setAutoCancel(true)
            .build()

        // 发送通知
        val notificationManager = context.getSystemService(NotificationManager::class.java)
        notificationManager?.notify(NOTIFICATION_ID, notification)
    }
}
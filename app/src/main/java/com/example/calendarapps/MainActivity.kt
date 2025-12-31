package com.example.calendarapps

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.calendarapps.model.Event
import com.example.calendarapps.util.CalendarUtils

class MainActivity : AppCompatActivity() {
    private lateinit var tvCalendarView: TextView
    private val eventList = mutableListOf<Event>()
    private val REQUEST_ADD_EVENT = 100
    private val REQUEST_EDIT_EVENT = 101

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 初始化控件
        tvCalendarView = findViewById(R.id.tv_calendar_view)
        findViewById<View>(R.id.btn_month).setOnClickListener { switchToMonthView() }
        findViewById<View>(R.id.btn_week).setOnClickListener { switchToWeekView() }
        findViewById<View>(R.id.btn_day).setOnClickListener { switchToDayView() }
        findViewById<View>(R.id.btn_add_event).setOnClickListener { addNewEvent() }

        // 默认显示月视图
        switchToMonthView()
    }

    // 切换到月视图
    private fun switchToMonthView() {
        val monthCalendarExample = """
        【2025年12月】
        日 一 二 三 四 五 六
        26 27 28 29 30 1  2  
        3  4  5  6  7  8  9  
        10 11 12 13 14 15 16  
        17 18 19 20 21 22 23  
        24 25 26 27 28 29 30  
        31 1  2  3  4  5  6  
    """.trimIndent()
        // 保留原有日程列表，拼接示例日历
        tvCalendarView.text = "月视图\n$monthCalendarExample\n\n日程列表：\n${getEventListText()}"
    }

    // 切换到周视图
    private fun switchToWeekView() {
        val weekCalendarExample = """
        【2025年12月第52周】
        日   一   二   三   四   五   六
        28  29  30  31   1   2   3  
    """.trimIndent()
        tvCalendarView.text = "周视图\n$weekCalendarExample\n\n日程列表：\n${getEventListText()}"
    }

    // 切换到日视图
    private fun switchToDayView() {
        val dayCalendarExample = """
        【2025年12月31日】
        时间：00:00 - 06:00  凌晨
        时间：06:00 - 12:00  上午
        时间：12:00 - 18:00  下午
        时间：18:00 - 23:59  晚上
    """.trimIndent()
        tvCalendarView.text = "日视图\n$dayCalendarExample\n\n日程列表：\n${getEventListText()}"
    }

    // 添加新日程
    private fun addNewEvent() {
        val intent = Intent(this, EditEventActivity::class.java)
        startActivityForResult(intent, REQUEST_ADD_EVENT)
    }

    // 获取日程列表文本
    private fun getEventListText(): String {
        return if (eventList.isEmpty()) {
            getString(R.string.no_events)
        } else {
            val sb = StringBuilder()
            eventList.forEach { event ->
                sb.append("${event.title} - ${CalendarUtils.formatDateTime(event.dateTime)}\n")
            }
            sb.toString()
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == RESULT_OK && data != null) {
            when (requestCode) {
                REQUEST_ADD_EVENT -> {
                    // 添加新日程
                    val newEvent = data.getSerializableExtra("event") as Event
                    eventList.add(newEvent)
                    CalendarUtils.setReminder(this, newEvent)
                    Toast.makeText(this, "日程添加成功", Toast.LENGTH_SHORT).show()
                    switchToMonthView() // 刷新视图
                }
                REQUEST_EDIT_EVENT -> {
                    // 编辑日程（预留扩展）
                }
            }
        }
    }
}
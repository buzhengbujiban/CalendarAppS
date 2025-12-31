package com.example.calendarapps

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.calendarapps.model.Event
import com.example.calendarapps.util.CalendarUtils
import java.util.*

class EditEventActivity : AppCompatActivity() {
    private lateinit var etTitle: EditText
    private lateinit var etReminder: EditText
    private lateinit var btnSelectDate: Button
    private lateinit var btnSelectTime: Button
    private lateinit var btnSave: Button
    private lateinit var btnDelete: Button
    private val selectedDateTime = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_event)

        // 初始化控件
        etTitle = findViewById(R.id.et_title)
        etReminder = findViewById(R.id.et_reminder)
        btnSelectDate = findViewById(R.id.btn_select_date)
        btnSelectTime = findViewById(R.id.btn_select_time)
        btnSave = findViewById(R.id.btn_save)
        btnDelete = findViewById(R.id.btn_delete)

        // 默认填充15分钟提醒
        etReminder.setText("15")

        // 选择日期
        btnSelectDate.setOnClickListener { showDatePicker() }

        // 选择时间
        btnSelectTime.setOnClickListener { showTimePicker() }

        // 保存日程
        btnSave.setOnClickListener { saveEvent() }

        // 删除按钮（简化版隐藏）
        btnDelete.visibility = View.GONE
    }

    // 显示日期选择器
    private fun showDatePicker() {
        val datePicker = DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                selectedDateTime.apply {
                    set(Calendar.YEAR, year)
                    set(Calendar.MONTH, month)
                    set(Calendar.DAY_OF_MONTH, dayOfMonth)
                }
                btnSelectDate.text = "$year-${month + 1}-$dayOfMonth"
            },
            selectedDateTime.get(Calendar.YEAR),
            selectedDateTime.get(Calendar.MONTH),
            selectedDateTime.get(Calendar.DAY_OF_MONTH)
        )
        datePicker.show()
    }

    // 显示时间选择器
    private fun showTimePicker() {
        val timePicker = TimePickerDialog(
            this,
            { _, hourOfDay, minute ->
                selectedDateTime.apply {
                    set(Calendar.HOUR_OF_DAY, hourOfDay)
                    set(Calendar.MINUTE, minute)
                }
                btnSelectTime.text = "$hourOfDay:${if (minute < 10) "0$minute" else minute}"
            },
            selectedDateTime.get(Calendar.HOUR_OF_DAY),
            selectedDateTime.get(Calendar.MINUTE),
            true
        )
        timePicker.show()
    }

    // 保存日程
    private fun saveEvent() {
        val title = etTitle.text.toString().trim()
        if (title.isEmpty()) {
            Toast.makeText(this, "请输入日程标题", Toast.LENGTH_SHORT).show()
            return
        }

        val reminderMinutes = try {
            etReminder.text.toString().trim().toInt()
        } catch (e: NumberFormatException) {
            15 // 默认15分钟
        }

        // 创建日程对象
        val event = Event(
            id = CalendarUtils.generateEventId(),
            title = title,
            dateTime = selectedDateTime.time,
            reminderMinutes = reminderMinutes
        )

        // 返回结果
        val intent = Intent().apply {
            putExtra("event", event)
        }
        setResult(RESULT_OK, intent)
        finish()
    }
}
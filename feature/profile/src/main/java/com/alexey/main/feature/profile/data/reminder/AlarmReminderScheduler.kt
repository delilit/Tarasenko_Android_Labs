package com.alexey.main.feature.profile.data.reminder

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.alexey.main.feature.profile.domain.repository.ReminderScheduler
import java.util.Calendar

class AlarmReminderScheduler(private val context: Context) : ReminderScheduler {

    override fun schedule(time: String, name: String) {
        val (hour, minute) = time.split(":").map { it.toInt() }
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.HOUR_OF_DAY, hour)
        calendar.set(Calendar.MINUTE, minute)
        calendar.set(Calendar.SECOND, 0)

        val intent = Intent(context, LessonReceiver::class.java).putExtra("name", name)
        val pendingIntent = PendingIntent.getBroadcast(
            context, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )

        val alarmManager = context.getSystemService(AlarmManager::class.java)
        alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, calendar.timeInMillis, pendingIntent)
    }
}

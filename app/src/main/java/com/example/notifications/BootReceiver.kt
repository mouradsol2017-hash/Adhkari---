package com.example.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.data.local.LocalAzkariRepository

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            val reminders = LocalAzkariRepository(context).getRemindersSnapshot()
            ReminderScheduler.syncReminders(context, reminders)
        }
    }
}

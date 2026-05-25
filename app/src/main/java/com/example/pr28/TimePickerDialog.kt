package com.example.pr28

import android.app.Dialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import java.util.Calendar

class MyTimePickerDialog : DialogFragment() {
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val c = Calendar.getInstance()
        val hour = c.get(Calendar.HOUR_OF_DAY)
        val minute = c.get(Calendar.MINUTE)

        return TimePickerDialog(activity, { _, h, m ->
            Toast.makeText(activity, "Время установлено: $h:$m", Toast.LENGTH_LONG).show()
        }, hour, minute, true)
    }
}
package com.example.pr28

import android.app.Dialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment

class TaskDialogFragment : DialogFragment() {
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val options = arrayOf("Изменить время", "Удалить задачу")

        return activity?.let {
            AlertDialog.Builder(it)
                .setTitle("Выберите действие")
                .setItems(options) { _, which ->
                    when (which) {
                        0 -> {
                            val timePicker = MyTimePickerDialog()
                            timePicker.show(parentFragmentManager, "timePicker")
                        }
                        1 -> Toast.makeText(it, "Задача удалена", Toast.LENGTH_SHORT).show()
                    }
                }
                .setNegativeButton("Отмена", null)
                .create()
        } ?: throw IllegalStateException("Activity не может быть null")
    }
}
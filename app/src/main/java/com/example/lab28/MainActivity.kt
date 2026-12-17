package com.example.lab28

import android.app.Activity
import android.os.Bundle
import com.example.lab28.databinding.ActivityMainBinding
import android.view.MotionEvent
import android.util.Patterns
import kotlin.math.abs

class MainActivity : Activity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.show.setOnClickListener { showForm() }
        var startX = 0f
        var startY = 0f
        binding.pad.setOnTouchListener { view, event ->
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    startX = event.x
                    startY = event.y
                }
                MotionEvent.ACTION_UP -> {
                    val dx = event.x - startX
                    if (abs(dx) > 60 * resources.displayMetrics.density &&
                        abs(dx) > abs(event.y - startY)) {
                        if (dx > 0) showForm() else clearForm()
                    } else view.performClick()
                }
            }
            true
        }
    }

    private fun showForm() = with(binding) {
        val years = age.text.toString().toIntOrNull()
        when {
            student.text.isBlank() -> student.error = "Введите имя"
            phone.text.count { it.isDigit() } < 5 -> phone.error = "Проверьте телефон"
            !Patterns.EMAIL_ADDRESS.matcher(email.text).matches() -> email.error = "Проверьте адрес"
            years == null || years !in 1..120 -> age.error = "Проверьте возраст"
            else -> result.text = "Имя: ${student.text}\nВозраст: $years\nТелефон: ${phone.text}\nПочта: ${email.text}"
        }
    }

    private fun clearForm() = with(binding) {
        for (field in listOf(student, phone, email, age)) {
            field.text.clear()
            field.error = null
        }
        result.text = "Анкета очищена"
    }
}

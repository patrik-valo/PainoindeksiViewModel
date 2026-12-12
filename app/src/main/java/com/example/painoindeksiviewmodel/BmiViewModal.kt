
package com.example.painoindeksiviewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {

    var height by mutableStateOf("1.88")
        private set

    var weight by mutableStateOf("90")
        private set

    private var bmiValue by mutableStateOf(0.0)

    val bmi: Double
        get() = bmiValue

    init {
        calculateBmi()
    }

    fun updateHeight(value: String) {
        height = value
        calculateBmi()
    }

    fun updateWeight(value: String) {
        weight = value
        calculateBmi()
    }

    private fun calculateBmi() {
        val h = height.replace(',', '.').toDoubleOrNull()
        val w = weight.replace(',', '.').toDoubleOrNull()

        bmiValue = if (h != null && w != null && h > 0) {
            w / (h * h)
        } else {
            0.0
        }
    }
}

package com.example.mobiilikehitys3

enum class ActivityLevel(val label: String, val multiplier: Double) {
    LIGHT("Light", 1.3),
    USUAL("Usual", 1.5),
    MODERATE("Moderate", 1.7),
    HARD("Hard", 2.0),
    VERY_HARD("Very hard", 2.2)
}

object CalorieCalculator {
    fun calculate(weightKg: Int, male: Boolean, activityLevel: ActivityLevel): Int {
        require(weightKg > 0)
        val baseCalories = if (male) {
            879.0 + 10.2 * weightKg
        } else {
            795.0 + 7.18 * weightKg
        }
        return (baseCalories * activityLevel.multiplier).toInt()
    }
}

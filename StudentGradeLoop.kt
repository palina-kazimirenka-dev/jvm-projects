package org.example.gradeloop

fun main() {
    var score = -1
    while (score < 0 || score > 100) {
        print("Enter student score (0-100): ")
        score = readln().toIntOrNull() ?: -1
        if (score < 0 || score > 100) println("Error: enter an integer from 0 to 100.")
    }

    val grade = when (score) {
        in 90..100 -> "A"
        in 75..89 -> "B"
        in 50..74 -> "C"
        in 30..49 -> "D"
        else -> "F"
    }

    println("Grade: $grade")
}

package org.example.gradeloop

fun main() {
    var score = -1
    while (score < 0 || score > 100) {
        print("Enter student score (0-100): ")
        score = readln().toIntOrNull() ?: -1
        if (score < 0 || score > 100) println("Error: enter an integer from 0 to 100.")
    }

    val grade =
        if (score >= 90) "A" else if (score >= 75) "B" else if (score >= 50) "C" else if (score >= 30) "D" else "F"
    println("Grade: $grade")
}

package org.example.fibbasic

fun main() {
    print("Enter position N (N >= 1): ")
    val n = readln().toIntOrNull() ?: 0

    if (n < 1) {
        println("Error: enter an integer greater than or equal to 1.")
        return
    }

    var a = 0L
    var b = 1L
    for (i in 1 until n) {
        val next = a + b
        a = b
        b = next
    }

    println("Fibonacci number #$n is: $a")
}

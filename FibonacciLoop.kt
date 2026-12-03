package org.example.fibloop

fun main() {
    var n = 0
    while (n < 1) {
        print("Enter position N (N >= 1): ")
        n = readln().toIntOrNull() ?: 0
        if (n < 1) println("Error: enter an integer greater than or equal to 1.")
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

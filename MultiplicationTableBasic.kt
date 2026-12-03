package org.example.multbasic

fun main() {
    print("Enter a number N: ")
    val n = readln().toIntOrNull()

    if (n == null) {
        println("Error: enter a valid integer.")
        return
    }

    for (i in 1..10) {
        println("$n * $i = ${n * i}")
    }
}

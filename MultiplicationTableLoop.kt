package org.example.multloop

fun main() {
    var n: Int? = null
    while (n == null) {
        print("Enter a number N: ")
        n = readln().toIntOrNull()
        if (n == null) println("Error: enter a valid integer.")
    }

    for (i in 1..10) {
        println("$n * $i = ${n * i}")
    }
}

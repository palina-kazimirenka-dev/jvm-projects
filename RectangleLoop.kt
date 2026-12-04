package org.example

fun main() {
    var length: Double
    while (true) {
        print("Enter the length of the rectangle: ")
        val input = readln().replace(',', '.').toDoubleOrNull()
        if (input != null && input > 0) {
            length = input
            break
        }
        println("Error: enter a number greater than zero.")
    }

    var width: Double
    while (true) {
        print("Enter the width of the rectangle: ")
        val input = readln().replace(',', '.').toDoubleOrNull()
        if (input != null && input > 0) {
            width = input
            break
        }
        println("Error: enter a number greater than zero.")
    }

    val perimeter = 2 * (length + width)
    val area = length * width

    println("Perimeter of a rectangle: $perimeter")
    println("Area of a rectangle: $area")
}

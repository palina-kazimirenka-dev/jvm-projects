package org.example

fun main() {
    print("Enter the length of the rectangle: ")
    val length = readln().replace(',', '.').toDoubleOrNull() ?: 0.0
    print("Enter the width of the rectangle: ")
    val width = readln().replace(',', '.').toDoubleOrNull() ?: 0.0
    if (length <= 0 || width <= 0) {
        println("Error. Length and width must be greater than 0.")
        return
    }
    val perimeter = 2 * (length + width)
    val area = length * width
    println("Perimeter of a rectangle: $perimeter")
    println("Area of a rectangle: $area")
}

package org.example.asciichar

fun main() {
    print("Enter text: ")
    val text = readln()

    val codesBuilder = StringBuilder()
    for (i in text.indices) {
        codesBuilder.append(text[i].code.toString())
        if (i < text.length - 1) codesBuilder.append(" ")
    }
    val asciiString = codesBuilder.toString()
    println("ASCII codes: $asciiString")

    val decodedBuilder = StringBuilder()
    var currentNumber = ""
    for (i in asciiString.indices) {
        val ch = asciiString[i]
        if (ch != ' ') {
            currentNumber += ch
        } else if (currentNumber.isNotEmpty()) {
            decodedBuilder.append(currentNumber.toInt().toChar().toString())
            currentNumber = ""
        }
    }
    if (currentNumber.isNotEmpty()) {
        decodedBuilder.append(currentNumber.toInt().toChar().toString())
    }

    println("Decoded text: $decodedBuilder")
}

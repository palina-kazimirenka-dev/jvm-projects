package org.example.asciisub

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
    var remaining = asciiString.trim()
    while (remaining.isNotEmpty()) {
        val spaceIndex = remaining.indexOf(' ')
        val codeStr: String
        if (spaceIndex == -1) {
            codeStr = remaining
            remaining = ""
        } else {
            codeStr = remaining.substring(0, spaceIndex)
            remaining = remaining.substring(spaceIndex + 1).trim()
        }
        decodedBuilder.append(codeStr.toInt().toChar().toString())
    }

    println("Decoded text: $decodedBuilder")
}

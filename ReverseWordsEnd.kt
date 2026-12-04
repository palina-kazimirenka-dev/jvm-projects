package org.example.reverseend

fun main() {
    print("Enter a phrase: ")
    var remaining = readln().trim()
    val result = StringBuilder()

    while (remaining.isNotEmpty()) {
        val lastSpaceIndex = remaining.lastIndexOf(' ')
        if (lastSpaceIndex == -1) {
            result.append(remaining)
            break
        } else {
            val word = remaining.substring(lastSpaceIndex + 1)
            result.append(word).append(" ")
            remaining = remaining.substring(0, lastSpaceIndex).trim()
        }
    }

    println("Result: $result")
}

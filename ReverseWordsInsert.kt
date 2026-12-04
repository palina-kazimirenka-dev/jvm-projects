package org.example.reverseinsert

fun main() {
    print("Enter a phrase: ")
    var remaining = readln().trim()
    val result = StringBuilder()

    while (remaining.isNotEmpty()) {
        val spaceIndex = remaining.indexOf(' ')
        if (spaceIndex == -1) {
            result.insert(0, remaining)
            break
        } else {
            val word = remaining.substring(0, spaceIndex)
            result.insert(0, " $word")
            remaining = remaining.substring(spaceIndex + 1).trim()
        }
    }

    println("Result: $result")
}

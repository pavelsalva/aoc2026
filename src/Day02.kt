import java.io.File
import java.util.LinkedList
import kotlin.collections.iterator

val charMap = hashMapOf<Char, Int>().apply {
    "roygbv".toCharArray().forEachIndexed { index, ch ->
        this[ch] = index
    }
}

val startingChar = 'r'

fun main() {
    val input = File("res/input_2").readText()

    //First part
    val distance = getCodeDistance(input)
    println(distance)

    //Second part
    val newCode = rearrangeCode(input)
    val newCodeDistance = getCodeDistance(newCode)
    println(newCodeDistance)
}


fun rearrangeCode(code: String): String {
    val oldList = LinkedList<Char>(code.toList())
    val newList = LinkedList<Char>()
    var currentChar = startingChar
    while (oldList.isNotEmpty()) {
        for (distance in charMap.size + 1 downTo  1 ) {
            oldList.find {
                (calcDistance(currentChar, it) == distance)
            }?.let {
                newList.add(it)
                oldList.remove(it)
                currentChar = it
                break
            }
        }
    }
    return newList.joinToString(separator = "")
}

fun getCodeDistance(code: String): Int {
    var currentChar = startingChar
    var distanceSum = 0
    code.forEach {
        distanceSum += calcDistance(currentChar, it)
        currentChar = it
    }

    return distanceSum
}

fun calcDistance(start: Char, end: Char): Int {
    val indexStart = charMap.get(start)!!
    val indexEnd = charMap.get(end)!!
    return if (indexStart >= indexEnd) {
        charMap.size - indexStart + indexEnd
    } else {
        indexEnd - indexStart
    }
}
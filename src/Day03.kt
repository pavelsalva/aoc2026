import java.io.File

val input = File("res/input_3").readText()
val lines = input.split('\n')
val maxSize = lines.get(0).length
val array = Array(maxSize) { Array<Boolean>(maxSize) { false } }.apply {
    lines.forEachIndexed { row, line ->
        line.forEachIndexed { col, ch ->
            this[row][col] = ch == '#'
        }
    }
}

fun main() {
    val count1 = getSquareCount(false)
    println(count1)
    val count2 = getSquareCount(true)
    println(count2)

}

fun getSquareCount(rotated: Boolean): Int {
    var count = 0
    for (x in 0..<maxSize) {
        for (y in 0..<maxSize) {

            val maxCalculatedSize = Math.min((maxSize - 1) - x, (maxSize - 1) - y)

            if(maxCalculatedSize == 0) {
                continue
            }

            if (array[x][y]) {
                count += findAlignedSquaresCountForItem(x, y, maxCalculatedSize)
            }
            if (rotated) {
                count += findRotatedSquaresCountForItem(x, y, maxCalculatedSize)
            }
        }
    }


    return count
}

fun findRotatedSquaresCountForItem(x: Int, y: Int, maxCalculatedSize: Int): Int {
    var count = 0

    for (size in 1..maxCalculatedSize) {

        val steps = size - 1

        val x2 = x + size
        val y2 = y

        val x3 = x + size
        val y3 = y + size

        val x4 = x
        val y4 = y + size

        for (step in 1..steps) {

            val newX1 = x + step
            val newY1 = y

            val newX2 = x2
            val newY2 = y2 + step

            val newX3 = x3 - step
            val newY3 = y3

            val newX4 = x4
            val newY4 = y4 - step

            if (array.getOrNull(newX1)?.getOrNull(newY1) == true &&
                array.getOrNull(newX2)?.getOrNull(newY2) == true &&
                array.getOrNull(newX3)?.getOrNull(newY3) == true &&
                array.getOrNull(newX4)?.getOrNull(newY4) == true
            ) {
                count++
            }
        }

    }


    return count
}

fun findAlignedSquaresCountForItem(x: Int, y: Int, maxCalculatedSize: Int): Int {
    var count = 0
    for (i in 1..maxCalculatedSize) {
        if (array[x + i][y] && array[x + i][y + i] && array[x][y + i]) {
            count++
        }
    }

    return count
}


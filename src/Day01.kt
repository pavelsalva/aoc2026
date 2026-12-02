import java.io.File
import kotlin.collections.iterator

fun main() {
    //First part
    solve1 { a, b -> a > b }
    //Second part
    solve1 { a, b -> a < b }
}

fun solve1(comp: (Int, Int) -> Boolean ) {
    val file = File("res/input_1")
    val hashmap = HashMap<Int, Int>()
    file.forEachLine {
        val i = it.toInt()
        if(hashmap.containsKey(i)) {
            hashmap[i] = hashmap[i]!! + 1
        } else {
            hashmap[i] = 1
        }
    }

    val count = 3
    val array = Array<Pair<Int,Int>>(count) { Pair(-1,-1) }

    for (key in hashmap) {
        for(i in (count-1) downTo 0) {

            if(array[i].second == -1 || comp(key.value, array[i].second)) {
                if (i < (count-1)) {
                    array[i+1] = array[i]
                }
                array[i] = Pair(key.key, key.value)
            }
        }
    }

    var result = 1
    array.forEach { result *= it.first }

    println(result)
}
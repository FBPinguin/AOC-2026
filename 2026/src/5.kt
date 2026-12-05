import java.io.File
import kotlin.collections.mutableSetOf

fun transformNumber(cur: Int, new: String): Int {
    return when {
        new == "oct" -> Integer.toString(cur, 8).toInt()
        new == "bksp" -> cur / 10;
        new.contains("->") -> cur.toString().replace(new.split("->")[0], new.split("->")[1]).toInt();
        new.startsWith("/") ->  cur / new.drop(1).toInt()
        new.startsWith("*") -> cur * new.drop(1).toInt()
        else -> cur * 10 + new.toInt()
    }
}

var numbers = mutableSetOf<Int>()

fun part1(iteration: Int, curValue: Int, allButtons: List<String>) {
    if (iteration >= 4) {
        return
    }
    numbers.add(curValue)
    for (button in allButtons) {
        part1(iteration+1, transformNumber(curValue, button), allButtons)
    }
}
fun part2(curValue: Int, allButtons: List<String>) {
    if (curValue>= 10000 || numbers.contains(curValue)) {
        return
    }
    numbers.add(curValue)
    for (button in allButtons) {
        part2(transformNumber(curValue, button), allButtons)
    }
}

fun main () {
    var lines = File("input").readLines();
    var values = lines.map { Regex("(?:\\[(.*?)\\])\\s?").findAll(it) }
    var allButtons = values[0].map{it.groupValues}.toList().map{it[1]};
    part1(0, 0, allButtons)
    println("solution to part 1: ${numbers.sum()}");
    numbers.clear()
    part2(0, allButtons)
    println("solution to part 2: ${numbers.sum()}");
}

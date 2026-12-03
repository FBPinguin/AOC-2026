import java.io.File

fun main() {
    var lines = File("input").readLines().map { it.toInt() };
    val counts = lines.groupingBy { it }
        .eachCount()
    val part1= counts.entries.sortedByDescending { it.value }
        .take(3).fold(1, {r,a->r*a.key})
    val part2= counts.entries.sortedBy{ it.value }
        .take(3).fold(1, {r,a->r*a.key})
    println("solution to part 1: $part1")
    println("solution to part 2: $part2")
    println(lines.groupingBy{it})
}
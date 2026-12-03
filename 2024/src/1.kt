import java.io.File
import kotlin.collections.forEach
import kotlin.collections.map
import kotlin.math.abs

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    var a = File("input").readLines();
    var left: List<Int> = a.map{s -> s.split(Regex("\\s+"))[0].toInt()}.sorted();
    var right: List<Int> = a.map{s -> s.split(Regex("\\s+"))[1].toInt()}.sorted();

    var acc = 0;
    for (i in 0..<left.size) {
        acc += abs(left[i] - right[i]);
    }

    println("solution 1: $acc");

    var freq: MutableMap<Int, Int> = mutableMapOf();

    right.forEach { i -> if (freq.containsKey(i)) freq[i] = freq[i]!! + 1 else freq[i] = 1 }
    var sum = left.map{ i -> i* (freq[i] ?: 0) }.sum()

    println("solution to part 2: ${sum}")
}
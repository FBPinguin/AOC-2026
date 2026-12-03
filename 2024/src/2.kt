import java.io.File
import kotlin.math.max

fun main() {
    var lines = File("input").readLines()
    var arrays = lines.map { it -> it.split(" ").map { it.toInt() } }
    var acc = 0
    for (array in arrays) {
        val sign = if (( array[0] - array[1]) > 0) 1 else -1;
        var succes = true;
        for (i in 1..array.size-2) {
            var difference = array[i] - array[i + 1]
            difference *= sign;
            if ( !(1<= difference && difference <= 3)) {
                succes = false;
                break;
            }
        }
        if (succes) {
            println("safe: $array")
            acc++;
        }
    }
    print("solution part 1: $acc")
}
import java.io.File
fun getMinimumLenght(barCode: String): Int {
    for (length in 1..<barCode.length) {
        val places = Array(length){""}
        var fail = false;
        for ((idx, element) in barCode.withIndex()) {
            val i = idx % length
            if (element == '?') {
                continue
            }
            if (places[i] != "" && places[i] != element.toString()) {
                fail = true
                break
            }
            places[i] = element.toString()
        }
        if (!fail) {
            println("$barCode - $length")
            return length;
        }

    }
    return barCode.length;
}

fun main() {
    val lines = File("input").readLines()
    val ans1 = lines.map { getMinimumLenght(it) }.sum()
    var concat = lines.fold("",{a,r -> a + r})
    val ans2 = getMinimumLenght(concat);
    println("solution to part 1: $ans1")
    println("solution to part 2: $ans2")
}
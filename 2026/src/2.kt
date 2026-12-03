import java.io.File

fun main() {
    var lines = File("input").readLines()[0];
    var next = "roygbv";
    var acc = 0
    var cur_index = 0;
    acc = 0;

    for (char in lines.chars()) {
        acc++;
        while (next[cur_index] != char.toChar()) {
            cur_index = (cur_index + 1) % next.length;
            acc++;

        }
        cur_index = (cur_index + 1) % next.length;
    }

    println("solution 1: ${acc - 1}")
    cur_index = 0;
    acc = 0;

    var mapping = lines.groupingBy { it }.eachCount()
    acc += (mapping['r']!!) * 6;
    acc += ((mapping['o'] ?: 1) -1) * 6;
    acc += ((mapping['g'] ?: 1)-1) * 6;
    acc += ((mapping['b'] ?: 1)-1 )* 6;
    acc += ((mapping['y'] ?: 1)-1 )* 6;
    acc += ((mapping['v'] ?: 1)-1 )* 6;
    var last_point = 0;
    for (ch in next.drop(1).reversed()) {

        if (mapping.containsKey(ch)) {

            while (next[last_point] != ch) {
                last_point= (last_point+ 1) % next.length;
                acc++;
            }
        }
    }
    println("solution 2: $acc")
}
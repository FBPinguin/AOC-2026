import java.io.File
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

fun main() {
    var lines = File("input").readLines();
    var map = mutableMapOf<Int, MutableSet<Int>>()
    for (i in 0..<lines.size) {
        for (j in 0..<lines[0].length) {

            if (!map.contains(i)) {
                map[i] = mutableSetOf()
            }
            if (lines[i][j] == '#') {
                map[i]!!.add(j)
            }
        }
    }
    var acc = 0
    for ((row, value) in map) {
        for (col in value) {
            for (col2 in value) {
                if (col == col2 || col > col2) {
                    continue;
                }
                val dist = abs(col - col2)
                val left_most = min(col, col2)
                val right_most = max(col,col2)
                if (row+dist >= map.size){
                    continue
                }

                if (!map.contains(row+dist)) {
                    continue;
                }
                if (map[row+dist]!!.contains(left_most) && map[row+dist]!!.contains(right_most)) {
                   acc++;
                }
            }
        }
    }


    var acc2 = 0;
    for ((row, value) in map) {
        for (col in value) {
            for (rot in 0..col) {
                val y = rot;
                val x = col-rot;
                if (row+y >= map.size) {
                    continue
                }
                for (col2 in map[row + y]!!) {
                    if (y == 0 && col2 == col) {
                        continue
                    }
                    if (col == col2) {
                        continue
                    }
                    val dist = abs(col - col2)
                    if (row+ dist + rot >= lines.size|| row + y >= map.size) {
                        continue
                    }
                    if (col2 < col) {
                        continue
                    }

                    if (!map[row + dist + rot]!!.contains(col + dist - rot)) {
                        continue
                    }

                    if (!map[row +dist]!!.contains(col - rot)) {
                        continue
                    }

                    acc2++;

                }
            }
        }
    }
    println("solution to problem 1: $acc")
    println("solution to problem 2: $acc2")
}
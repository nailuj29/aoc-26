import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.sqrt

fun main() {
    tailrec fun charAtIndex(seed: String, idx: Long): Char {
        if (idx < seed.length) return seed[idx.toInt()]
        val stepCount = ceil((-1 + sqrt(1.0 - 4 * (2 * seed.length - 2 * (idx + 1)))) / 2).toLong() // 1-based indexes are evil btw
        val length = stepCount * (stepCount + 1) / 2 + seed.length - 1
        return charAtIndex(seed, stepCount - (idx - length) - 1)
    }

    fun solve(input: List<String>, offset: Long): String {
        val seed = input[0].split(" ")[1]
        val start = input[1].split(" ")[2].toLong() + offset
        val length = input[2].split(" ")[2].toInt()

        val sb = StringBuilder()

        for (i in 0..<length) {
            sb.append(charAtIndex(seed, start - 1 + i))
        }

        return sb.toString()
    }


    val testInput = readInput("day8_test")

    check(solve(testInput, 0) == "dceacbed")
    check(solve(testInput, 100000000000000) == "edebcaac")

    val input = readInput("day8")
    println(solve(input, 0))
    println(solve(input, 100000000000000))
}
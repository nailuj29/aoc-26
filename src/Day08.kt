import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.sqrt

fun main() {
    fun part1(input: List<String>): String {
        var seed = input[0].split(" ")[1]
        val start = input[1].split(" ")[2].toInt()
        val length = input[2].split(" ")[2].toInt()

        var i = 1
        while (seed.length < start + length) {
            val nextStart = i - 1
            val nextEnd = nextStart + i
            val toAdd = seed.subSequence(nextStart, nextEnd).reversed()
            seed += toAdd

            i++
        }

        return seed.substring(start - 1, start + length - 1)
    }

    tailrec fun charAtIndex(seed: String, idx: Long): Char {
        if (idx < seed.length) return seed[idx.toInt()]
        val stepCount = ceil((-1 + sqrt(1.0 - 4 * (2 * seed.length - 2 * (idx + 1)))) / 2).toLong() // 1-based indexes are evil btw
        val length = stepCount * (stepCount + 1) / 2 + seed.length - 1
        return charAtIndex(seed, stepCount - (idx - length) - 1)
    }

    fun part2(input: List<String>): String {
        val offset = 100000000000000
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

    check(part1(testInput) == "dceacbed")
    check(part2(testInput) == "edebcaac")

    val input = readInput("day8")
    println(part1(input))
    println(part2(input))
}
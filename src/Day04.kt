fun main() {
    fun findSmallestPattern(barcode: String): Long {
        val colors = "roygbv"
        val indices = colors.map { it to mutableListOf<Int>() }.toMap()

        for (i in barcode.indices) {
            indices[barcode[i]]?.add(i + 1)
        }

        for (i in barcode.indices) {
            val positions = colors.map { it to indices[it]!!.map { idx -> idx % (i + 1) }.toSet() }.toMap()

            var targetCount = 0
            val set = mutableSetOf<Int>()
            for (c in colors) {
                targetCount += positions[c]!!.size
                set.addAll(positions[c]!!)
            }

            if (set.size == targetCount) {
                return (i + 1).toLong()
            }
        }

        return 0
    }

    fun part1(input: List<String>): Long {
        var sum = 0L

        for (line in input) {
            sum += findSmallestPattern(line)
        }

        return sum
    }

    fun part2(input: List<String>): Long {
        val barcode = input.joinToString("")
        return findSmallestPattern(barcode)
    }

    val testInput = readInput("day4_test")
    val testInput2 = readInput("day4_test2")

    check(part1(testInput) == 16L)
    check(part2(testInput2) == 16L)

    val input = readInput("day4")
    println(part1(input))
    println(part2(input))
}
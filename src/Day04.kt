fun main() {
    fun findSmallestPattern(barcode: String): Long {
        val rIndices = mutableListOf<Int>()
        val oIndices = mutableListOf<Int>()
        val yIndices = mutableListOf<Int>()
        val gIndices = mutableListOf<Int>()
        val bIndices = mutableListOf<Int>()
        val vIndices = mutableListOf<Int>()

        for (i in barcode.indices) {
            when (barcode[i]) {
                'r' -> rIndices.add(i + 1)
                'o' -> oIndices.add(i + 1)
                'y' -> yIndices.add(i + 1)
                'g' -> gIndices.add(i + 1)
                'b' -> bIndices.add(i + 1)
                'v' -> vIndices.add(i + 1)
            }
        }

        for (i in barcode.indices) {
            val rPositions = rIndices.map { it % (i + 1) }.toSet()
            val oPositions = oIndices.map { it % (i + 1) }.toSet()
            val yPositions = yIndices.map { it % (i + 1) }.toSet()
            val gPositions = gIndices.map { it % (i + 1) }.toSet()
            val bPositions = bIndices.map { it % (i + 1) }.toSet()
            val vPositions = vIndices.map { it % (i + 1) }.toSet()

            var targetCount = 0
            val set = mutableSetOf<Int>()
            if (barcode.contains("r")) {
                targetCount += rPositions.size
                set.addAll(rPositions)
            }
            if (barcode.contains("o")) {
                targetCount += oPositions.size
                set.addAll(oPositions)
            }
            if (barcode.contains("y")) {
                targetCount += yPositions.size
                set.addAll(yPositions)
            }
            if (barcode.contains("g")) {
                targetCount += gPositions.size
                set.addAll(gPositions)
            }
            if (barcode.contains("b")) {
                targetCount += bPositions.size
                set.addAll(bPositions)
            }
            if (barcode.contains("v")) {
                targetCount += vPositions.size
                set.addAll(vPositions)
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
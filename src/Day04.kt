fun main() {
    fun part1(input: List<String>): Long {
        var sum = 0L

        for (line in input) {
            val rIndices = mutableListOf<Int>()
            val oIndices = mutableListOf<Int>()
            val yIndices = mutableListOf<Int>()
            val gIndices = mutableListOf<Int>()
            val bIndices = mutableListOf<Int>()
            val vIndices = mutableListOf<Int>()

            for (i in line.indices) {
                when (line[i]) {
                    'r' -> rIndices.add(i + 1)
                    'o' -> oIndices.add(i + 1)
                    'y' -> yIndices.add(i + 1)
                    'g' -> gIndices.add(i + 1)
                    'b' -> bIndices.add(i + 1)
                    'v' -> vIndices.add(i + 1)
                }
            }

            for (i in line.indices) {
                val rPositions = rIndices.map { it % (i + 1) }.toSet()
                val oPositions = oIndices.map { it % (i + 1) }.toSet()
                val yPositions = yIndices.map { it % (i + 1) }.toSet()
                val gPositions = gIndices.map { it % (i + 1) }.toSet()
                val bPositions = bIndices.map { it % (i + 1) }.toSet()
                val vPositions = vIndices.map { it % (i + 1) }.toSet()

                var targetCount = 0
                val set = mutableSetOf<Int>()
                if (line.contains("r")) {
                    targetCount += rPositions.size
                    set.addAll(rPositions)
                }
                if (line.contains("o")) {
                    targetCount += oPositions.size
                    set.addAll(oPositions)
                }
                if (line.contains("y")) {
                    targetCount += yPositions.size
                    set.addAll(yPositions)
                }
                if (line.contains("g")) {
                    targetCount += gPositions.size
                    set.addAll(gPositions)
                }
                if (line.contains("b")) {
                    targetCount += bPositions.size
                    set.addAll(bPositions)
                }
                if (line.contains("v")) {
                    targetCount += vPositions.size
                    set.addAll(vPositions)
                }

                if (set.size == targetCount) {
                    sum += i + 1
                    break
                }
            }
        }

        return sum
    }

    fun part2(input: List<String>): Long {
        val line = input.joinToString("")
        val rIndices = mutableListOf<Int>()
        val oIndices = mutableListOf<Int>()
        val yIndices = mutableListOf<Int>()
        val gIndices = mutableListOf<Int>()
        val bIndices = mutableListOf<Int>()
        val vIndices = mutableListOf<Int>()

        for (i in line.indices) {
            when (line[i]) {
                'r' -> rIndices.add(i + 1)
                'o' -> oIndices.add(i + 1)
                'y' -> yIndices.add(i + 1)
                'g' -> gIndices.add(i + 1)
                'b' -> bIndices.add(i + 1)
                'v' -> vIndices.add(i + 1)
            }
        }

        for (i in line.indices) {
            val rPositions = rIndices.map { it % (i + 1) }.toSet()
            val oPositions = oIndices.map { it % (i + 1) }.toSet()
            val yPositions = yIndices.map { it % (i + 1) }.toSet()
            val gPositions = gIndices.map { it % (i + 1) }.toSet()
            val bPositions = bIndices.map { it % (i + 1) }.toSet()
            val vPositions = vIndices.map { it % (i + 1) }.toSet()

            var targetCount = 0
            val set = mutableSetOf<Int>()
            if (line.contains("r")) {
                targetCount += rPositions.size
                set.addAll(rPositions)
            }
            if (line.contains("o")) {
                targetCount += oPositions.size
                set.addAll(oPositions)
            }
            if (line.contains("y")) {
                targetCount += yPositions.size
                set.addAll(yPositions)
            }
            if (line.contains("g")) {
                targetCount += gPositions.size
                set.addAll(gPositions)
            }
            if (line.contains("b")) {
                targetCount += bPositions.size
                set.addAll(bPositions)
            }
            if (line.contains("v")) {
                targetCount += vPositions.size
                set.addAll(vPositions)
            }

            if (set.size == targetCount) {
                return i.toLong() + 1
            }
        }

        return -1
    }

    val testInput = readInput("day4_test")
    val testInput2 = readInput("day4_test2")

    check(part1(testInput) == 16L)
    check(part2(testInput2) == 16L)

    val input = readInput("day4")
    println(part1(input))
    println(part2(input))
}
fun main() {
    fun part1(input: List<String>): Long {
        var squareCount = 0L
        for (row in input.indices) {
            for (col in input[0].indices) {
                for (size in 1..(input.size - col)) {
                    try {
                        if (input[col][row] == '#' // Top left
                            && input[col + size][row] == '#' // Bottom Left
                            && input[col][row + size] == '#' // Top Right
                            && input[col + size][row + size] == '#' // Bottom Right
                        ) {
                            squareCount++
                        }
                    } catch (e: Exception) {}
                }
            }
        }

        return squareCount
    }

    fun part2(input: List<String>): Long {
        val squares = mutableSetOf<Set<Pair<Int, Int>>>()
        for (row in input.indices) {
            for (col in input.indices) {
                for (size in 1..(input.size - col)) {
                    for (skew in 0..(input.size)) {
                        try {
                            val topLeft = col to row + skew
                            val bottomLeft = col + size - skew to row
                            val topRight = col + skew to row + size
                            val bottomRight = col + size to row + size - skew
                            if (input[col][row + skew] == '#' // Top left
                                && input[col + size - skew][row] == '#' // Bottom Left
                                && input[col + skew][row + size] == '#' // Top Right
                                && input[col + size][row + size - skew] == '#' // Bottom Right
                            ) {
                                squares.add(setOf(topLeft, bottomLeft, topRight, bottomRight))
                            }
                        } catch (e: Exception) {}
                    }
                }
            }
        }

        return squares.size.toLong()
    }

    val testInput = readInput("day3_test")
    val testInput2 = readInput("day3_test2")

    check(part1(testInput) == 30L)
    check(part2(testInput2) == 5L)

    val input = readInput("day3")
    println(part1(input))
    println(part2(input))
}
val upConnections = mutableSetOf('F', '|', '7')
val downConnections = mutableSetOf('L', '|', 'J')
val leftConnections = mutableSetOf('F', '-', 'L')
val rightConnections = mutableSetOf('J', '-', '7')

val upObstructions = mutableSetOf('-', '#', 'L', 'J')
val downObstructions = mutableSetOf('-', '#', 'F', '7')
val leftObstructions = mutableSetOf('|', '#', '7', 'J')
val rightObstructions = mutableSetOf('|', '#', 'L', 'F')

val times = mutableMapOf(
    '|' to 2,
    '-' to 3,
    'F' to 5,
    '7' to 7,
    'L' to 11,
    'J' to 13,
)

fun main() {
    fun deducedTrace(
        upConn: Boolean,
        downConn: Boolean,
        leftConn: Boolean,
        rightConn: Boolean,
        upObs: Boolean,
        downObs: Boolean,
        leftObs: Boolean,
        rightObs: Boolean
    ): Char {
        if (upConn && downConn || leftObs && rightObs) return '|'
        if (leftConn && rightConn || upObs && downObs) return '-'
        if (downConn && rightConn || upObs && leftObs) return 'F'
        if (downConn && leftConn || upObs && rightObs) return '7'
        if (upConn && rightConn || downObs && leftObs) return 'L'
        if (upConn && leftConn || downObs && rightObs) return 'J'
        return '.'
    }

    fun part1(input: List<String>): Long {
        val grid = input.map { it.toMutableList() }.toMutableList()
        var wasModified = true
        while (wasModified) {
            wasModified = false
            for (y in grid.indices) {
                for (x in grid.indices) {
                    val c = grid[y][x]
                    if (c != '.') continue

                    var canConnectUp = false
                    var canConnectDown = false
                    var canConnectLeft = false
                    var canConnectRight = false

                    var obstructedUp = true
                    var obstructedDown = true
                    var obstructedLeft = true
                    var obstructedRight = true

                    try {
                        val cup = grid[y - 1][x]
                        canConnectUp = cup in upConnections
                        obstructedUp = cup in upObstructions
                    } catch (e: Exception) {
                    }

                    try {
                        val cdown = grid[y + 1][x]
                        canConnectDown = cdown in downConnections
                        obstructedDown = cdown in downObstructions
                    } catch (e: Exception) {
                    }

                    try {
                        val cleft = grid[y][x - 1]
                        canConnectLeft = cleft in leftConnections
                        obstructedLeft = cleft in leftObstructions
                    } catch (e: Exception) {
                    }

                    try {
                        val cright = grid[y][x + 1]
                        canConnectRight = cright in rightConnections
                        obstructedRight = cright in rightObstructions
                    } catch (e: Exception) {
                    }

                    val newChar = deducedTrace(
                        canConnectUp,
                        canConnectDown,
                        canConnectLeft,
                        canConnectRight,
                        obstructedUp,
                        obstructedDown,
                        obstructedLeft,
                        obstructedRight
                    )

                    if (newChar != '.') {
                        wasModified = true
                        grid[y][x] = newChar
                    }
                }
            }
        }

        var time = 0L

        for (y in grid.indices) {
            for (x in grid.indices) {
                val c = grid[y][x]
                if (c in times) {
                    time += times[c]!! * (1 + y + x * 1000)
                }
            }
        }

        return time
    }

    fun part2(input: List<String>): Long {
        val grid = input.map { it.toMutableList() }.toMutableList()
        var wasModified = true
        while (wasModified) {
            wasModified = false
            for (y in grid.indices) {
                for (x in grid.indices) {
                    val c = grid[y][x]
                    if (c != '.') continue

                    var canConnectUp = false
                    var canConnectDown = false
                    var canConnectLeft = false
                    var canConnectRight = false

                    var obstructedUp = true
                    var obstructedDown = true
                    var obstructedLeft = true
                    var obstructedRight = true

                    try {
                        val cup = grid[y - 1][x]
                        canConnectUp = cup in upConnections
                        obstructedUp = cup in upObstructions
                    } catch (e: Exception) {
                    }

                    try {
                        val cdown = grid[y + 1][x]
                        canConnectDown = cdown in downConnections
                        obstructedDown = cdown in downObstructions
                    } catch (e: Exception) {
                    }

                    try {
                        val cleft = grid[y][x - 1]
                        canConnectLeft = cleft in leftConnections
                        obstructedLeft = cleft in leftObstructions
                    } catch (e: Exception) {
                    }

                    try {
                        val cright = grid[y][x + 1]
                        canConnectRight = cright in rightConnections
                        obstructedRight = cright in rightObstructions
                    } catch (e: Exception) {
                    }

                    val newChar = deducedTrace(
                        canConnectUp,
                        canConnectDown,
                        canConnectLeft,
                        canConnectRight,
                        obstructedUp,
                        obstructedDown,
                        obstructedLeft,
                        obstructedRight
                    )

                    if (newChar != '.') {
                        wasModified = true
                        grid[y][x] = newChar
                    }
                }
            }
        }

        // Fancy backtracking goes here :D

        var time = 0L

        for (y in grid.indices) {
            for (x in grid.indices) {
                val c = grid[y][x]
                if (c in times) {
                    time += times[c]!! * (1 + y + x * 1000)
                }
            }
        }

        return time
    }

    val testInput = readInput("day9_test")

    check(part1(testInput) == 290521L)
    check(part2(testInput) == 662985L)

    val input = readInput("day9")
    println(part1(input))
    println(part2(input))
}
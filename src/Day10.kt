import kotlin.math.abs

fun main() {
    fun heuristic(start: Pair<Int, Int>, end: Pair<Int, Int>): Int {
        return abs(end.first - start.first) + abs(end.second - start.second)
    }

    fun astar(grid: List<List<Boolean>>, start: Pair<Int, Int>, end: Pair<Int, Int>): Set<Pair<Int, Int>> {
        val openSet = mutableListOf(start)
        val cameFrom = mutableMapOf<Pair<Int, Int>, Pair<Int, Int>>()

        val gscore = mutableMapOf(start to 0)
        val fscore = mutableMapOf(start to heuristic(start, end))

        while (openSet.isNotEmpty()) {
            val current = openSet.minBy { fscore[it] ?: 10000000 }

            if (current == end) {
                val path = mutableSetOf(current)
                var thisNode = current
                while (thisNode in cameFrom.keys) {
                    thisNode = cameFrom[thisNode]!!
                    path.add(thisNode)
                }
                return path
            }

            openSet.remove(current)
            for (dir in listOf(1 to 0, -1 to 0, 0 to 1, 0 to -1)) {
                val neighbor = dir.first + current.first to dir.second + current.second
                try {
                    if (!grid[neighbor.second][neighbor.first]) throw IndexOutOfBoundsException("Wall")
                } catch (ioobe: IndexOutOfBoundsException) { continue }
                val tentativeGScore = (gscore[current] ?: 10000000) + 1
                if (tentativeGScore < (gscore[neighbor] ?: 10000000)) {
                    cameFrom[neighbor] = current
                    gscore[neighbor] = tentativeGScore
                    fscore[neighbor] = tentativeGScore + heuristic(neighbor, end)
                    if (openSet.none { it == neighbor }) {
                        openSet.add(neighbor)
                    }
                }
            }
        }

        return emptySet()
    }

//    fun astarMulti(grid: List<List<Boolean>>, starts: Set<Pair<Int, Int>>, ends: Set<Pair<Int, Int>>): Long {
//        val openSets = starts.map { mutableListOf(it) }
//        val cameFrom = mutableMapOf<Pair<Int, Int>, Pair<Int, Int>>()
//
//        val gscores = starts.map { mutableMapOf(it to 0) }
//        val fscores = starts.map { start -> ends.associate { end -> start to heuristic(start, end) }.toMutableMap() }
//
//        while (openSets.all { it.isNotEmpty() }) {
//            val currents = openSets.map { os ->
//                os.minBy {
//                    for (fs in fscores) {
//                        if (it in fs) {
//                            return@minBy fs[it]!!
//                        }
//                    }
//                    return@minBy 10000000
//                }
//            }
//
//            if (currents.all { it in ends }) {
//                val path = mutableSetOf(current)
//                var thisNode = current
//                while (thisNode in cameFrom.keys) {
//                    thisNode = cameFrom[thisNode]!!
//                    path.add(thisNode)
//                }
//                return path // deal w ts last - 12:30am julian
//            }
//
//            openSet.remove(current)
//            for (dir in listOf(1 to 0, -1 to 0, 0 to 1, 0 to -1)) {
//                val neighbor = dir.first + current.first to dir.second + current.second
//                try {
//                    if (!grid[neighbor.second][neighbor.first]) throw IndexOutOfBoundsException("Wall")
//                } catch (ioobe: IndexOutOfBoundsException) { continue }
//                val tentativeGScore = (gscore[current] ?: 10000000) + 1
//                if (tentativeGScore < (gscore[neighbor] ?: 10000000)) {
//                    cameFrom[neighbor] = current
//                    gscore[neighbor] = tentativeGScore
//                    fscore[neighbor] = tentativeGScore + heuristic(neighbor, end)
//                    if (openSet.none { it == neighbor }) {
//                        openSet.add(neighbor)
//                    }
//                }
//            }
//        }
//
//        return 0
//    }

    fun part1(input: List<String>): Long {
        val grids = input.joinToString("\n").split("\n\n").map { it.split("\n") }

        var total = 1L

        for (grid in grids) {
            val boolGrid = mutableListOf<MutableList<Boolean>>()
            val robotPos = mutableSetOf<Pair<Int, Int>>()
            val shelterPos = mutableSetOf<Pair<Int, Int>>()
            for (y in grid.indices) {
                boolGrid.add(mutableListOf())
                for (x in grid[y].indices) {
                    val c = grid[y][x]

                    if (c == '@') {
                        robotPos += x to y
                    } else if (c == 'S') {
                        shelterPos += x to y
                    }

                    boolGrid[y].add(c != '#')
                }
            }

            var count = 0
            for (bot in robotPos) {
                var min = Int.MAX_VALUE
                for (shelter in shelterPos) {
                    val path = astar(boolGrid, bot, shelter)
                    val commands = path.size - 1
                    if (commands < min && commands != -1) {
                        min = commands
                    }
                }

                count += min
            }

            total *= count
        }

        return total
    }

    fun part2(input: List<String>): Long {
        return -1L
    }

    val testInput = readInput("day10_test")

    check(part1(testInput) == 48384L)
    check(part2(testInput) == 21L * 16 * 34)

    val input = readInput("day10")
    println(part1(input))
    println(part2(input))
}
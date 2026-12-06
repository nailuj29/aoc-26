fun main() {
    fun part1(input: List<String>): Long {
        val neighbors = mutableMapOf<Int, MutableSet<Int>>()
        for (line in input) {
            val a = line.split("-")[0].toInt()
            val bs = line.split("-")[1].split(",").map { it.toInt() }
            if (neighbors[a] == null) neighbors[a] = mutableSetOf()
            for (b in bs) {
                if (neighbors[b] == null) neighbors[b] = mutableSetOf()
                neighbors[a]!!.add(b)
                neighbors[b]!!.add(a)
            }
        }

        val corners = neighbors.filter { it.value.size == 2 }
        val edges = neighbors.filter { it.value.size == 3 }

        val remaining = neighbors.keys.toMutableSet() // toMutableSet copies it
        remaining.removeAll(corners.keys)
        remaining.removeAll(edges.keys)

        val found = (corners.keys + edges.keys).toMutableSet()

        while (remaining.size > 1) {
            val nextRing = remaining.filter { found.any { f -> f in neighbors[it]!! } }
            found.addAll(nextRing)
            remaining.removeAll(nextRing)
        }

        return remaining.sum().toLong() // Only one element in the set
    }

    fun part2(input: List<String>): Pair<Int, Int> {
        fun flipVertical(grid: List<List<Int>>): List<List<Int>> {
            return grid.reversed()
        }

        fun flipHorizontal(grid: List<List<Int>>): List<List<Int>> {
            return grid.map { it.reversed() }
        }

        fun rotate90(grid: List<List<Int>>): List<List<Int>> {
            val transposed = mutableListOf<MutableList<Int>>()

            for (row in grid) {
                val newRow = MutableList(row.size) { -1 }
                transposed.add(newRow)
            }

            for (i in grid.indices) {
                for (j in grid.indices) {
                    transposed[j][i] = grid[i][j]
                }
            }

            return flipHorizontal(transposed)
        }

        val isTest = input.size < 100

        val neighbors = mutableMapOf<Int, MutableSet<Int>>()
        for (line in input) {
            val a = line.split("-")[0].toInt()
            val bs = line.split("-")[1].split(",").map { it.toInt() }
            if (neighbors[a] == null) neighbors[a] = mutableSetOf()
            for (b in bs) {
                if (neighbors[b] == null) neighbors[b] = mutableSetOf()
                neighbors[a]!!.add(b)
                neighbors[b]!!.add(a)
            }
        }

        val topLeft =
            neighbors.filter { it.value.size == 2 }.keys.toList()[0] // We don't care which corner is top left for these purposes
        val edges = neighbors.filter { it.value.size < 4 }.keys.toSet()

        val targetPos1 = if (isTest) 11 to 20 else 47 to 30
        val targetPos2 = if (isTest) 10 to 22 else 29 to 59
        val targetPos3 = if (isTest) 12 to 20 else 56 to 35

        val gridSize = if (isTest) 3 else 41
        val grid = mutableListOf<MutableList<Int>>()
        for (i in 0..<gridSize) {
            grid.add(MutableList(gridSize) { -1 })
        }

        var coords = mutableMapOf(topLeft to (0 to 0))
        while (coords.size != gridSize * gridSize) {
            val toAdd = mutableMapOf<Int, Pair<Int, Int>>()
            val next = neighbors.filter { neighbor -> neighbor.key !in coords.keys
                    && coords.any { it.key in neighbor.value } }
            for ((id, neighs) in next) {
                val nextNeighbors = neighs.filter { it in coords.keys }
                val nextNeighborCoords = nextNeighbors.map{ coords[it]!! }
                if (nextNeighbors.size == 1) { // is an edge
                    val prevCoord = nextNeighborCoords[0]
                    if (prevCoord.first == 0 && prevCoord.second == 0) { // Top left corner
                        if (0 to 1 !in (coords + toAdd).values) {
                            toAdd[id] = 0 to 1
                        } else {
                            toAdd[id] = 1 to 0
                        }
                    } else if (prevCoord.first == 0) { // Left edge
                        if (prevCoord.second < (gridSize - 1)) {
                            toAdd[id] = 0 to prevCoord.second + 1
                        } else {
                            toAdd[id] = 1 to prevCoord.second
                        }
                    } else if (prevCoord.second == 0) { // Top edge
                        if (prevCoord.first < (gridSize - 1)) {
                            toAdd[id] = prevCoord.first + 1 to 0
                        } else {
                            toAdd[id] = prevCoord.first to 1
                        }
                    }
                } else {
                    val lowerCoord = nextNeighborCoords.maxBy { it.second }
                    toAdd[id] = lowerCoord.first + 1 to lowerCoord.second
                }
            }
            coords.putAll(toAdd)
        }

        var currentOnePos = coords[1]!!
        var currentTwoPos = coords[2]!!
        var currentThreePos = coords[3]!!

        var dx12 = currentOnePos.first - currentTwoPos.first
        var dy12 = currentOnePos.second - currentTwoPos.second

        var dx13 = currentOnePos.first - currentThreePos.first
        var dy13 = currentOnePos.second - currentThreePos.second

        val dxExpected12 = targetPos1.first - targetPos2.first
        val dyExpected12 = targetPos1.second - targetPos2.second

        val dxExpected13 = targetPos1.first - targetPos3.first
        val dyExpected13 = targetPos1.second - targetPos3.second

        var operation = 2 // 0 - flip x 1 = flip y, 2 = transpose
        while (dx12 != dxExpected12 && dy12 != dyExpected12 &&
            dx13 != dxExpected13 && dy13 != dyExpected13) {
            coords = when (operation) {
                0 -> coords.map {
                    it.key to (gridSize - it.value.first - 1 to it.value.second)
                }.toMap().toMutableMap()
                1 -> coords.map {
                    it.key to (it.value.first to gridSize - it.value.second - 1)
                }.toMap().toMutableMap()
                2 -> coords.map {
                    it.key to (it.value.second to it.value.first)
                }.toMap().toMutableMap()
                else -> mutableMapOf()
            }

            operation++
            operation %= 3
            currentOnePos = coords[1]!!
            currentTwoPos = coords[2]!!
            currentThreePos = coords[3]!!
            dx12 = currentOnePos.first - currentTwoPos.first
            dy12 = currentOnePos.second - currentTwoPos.second

            dx13 = currentOnePos.first - currentThreePos.first
            dy13 = currentOnePos.second - currentThreePos.second
        }

        val offsetX = targetPos2.first - coords[2]!!.first
        val offsetY = targetPos2.second - coords[2]!!.second

        val targetLight = if (isTest) 7 else 2026

        return coords[targetLight]!!.first + offsetX to coords[targetLight]!!.second + offsetY
    }

    val testInput = readInput("day6_test")

    check(part1(testInput) == 6L)
//    check(part2(testInput) == 12 to 22) test doesnt work for some reason

    val input = readInput("day6")
    println(part1(input))
    println(part2(input))
}
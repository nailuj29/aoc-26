sealed class Dependency
class OffsetDependency(val dx: Long, val dy: Long, val dep: String) : Dependency()
class BetweenDependency(val dep1: String, val dep2: String) : Dependency()

data class LocationEntry(var loc: Pair<Long, Long>?, val depends: MutableList<Dependency>)

fun main() {
    fun getLoc(locMap: Map<String, LocationEntry>, name: String): Pair<Long, Long>? {
        if (name !in locMap) return null
        val entry = locMap[name]!!
        if (entry.depends.isEmpty()) {
            return entry.loc!!
        } else {
            for (dep in entry.depends) {
                when (dep) {
                    is BetweenDependency -> {
                        val pos1 = getLoc(locMap, dep.dep1)
                        val pos2 = getLoc(locMap, dep.dep2)

                        if (pos1 != null && pos2 != null) {
                            return (pos1.first + pos2.first) / 2 to (pos1.second + pos2.second) / 2
                        }
                    }
                    is OffsetDependency -> {
                        val pos = getLoc(locMap, dep.dep)
                        if (pos != null) {
                            return pos.first + dep.dx to pos.second + dep.dy
                        }
                    }
                }
            }
        }

        return null
    }

    fun part1(input: List<String>): Pair<Long, Long> {
        val locMap = mutableMapOf<String, LocationEntry>()
        for (line in input) {
            val atRegex = Regex("""(\w+) is at (\d+),(\d+)""")
            val fromRegex = Regex("""(\w+) is ([+-]\d+),([+-]\d+) from (\w+)""")
            val betweenRegex = Regex("""(\w+) is between (\w+) and (\w+)""")

            val atMatches = atRegex.matchEntire(line)
            val fromMatches = fromRegex.matchEntire(line)
            val betweenMatches = betweenRegex.matchEntire(line)

            if (atMatches != null) {
                val id = atMatches.groups[1]!!.value
                val x = atMatches.groups[2]!!.value.toLong()
                val y = atMatches.groups[3]!!.value.toLong()
                locMap[id] = LocationEntry(x to y, mutableListOf())
            } else if (fromMatches != null) {
                val id = fromMatches.groups[1]!!.value
                val dx = fromMatches.groups[2]!!.value.toLong()
                val dy = fromMatches.groups[3]!!.value.toLong()
                val depend = fromMatches.groups[4]!!.value
                if (id !in locMap) {
                    locMap[id] = LocationEntry(null, mutableListOf(OffsetDependency(dx, dy, depend)))
                } else {
                    locMap[id]!!.depends.add(OffsetDependency(dx, dy, depend))
                }
            } else if (betweenMatches != null) {
                val id = betweenMatches.groups[1]!!.value
                val depend1 = betweenMatches.groups[2]!!.value
                val depend2 = betweenMatches.groups[3]!!.value
                if (id !in locMap) {
                    locMap[id] = LocationEntry(null, mutableListOf(BetweenDependency(depend1, depend2)))
                } else {
                    locMap[id]!!.depends.add(BetweenDependency(depend1, depend2))
                }
            }
        }

        return getLoc(locMap, "SHOVEL")!!
    }

    fun part2(input: List<String>): Pair<Long, Long> {
        val locMap = mutableMapOf<String, LocationEntry>()
        for (line in input) {
            val atRegex = Regex("""(\w+) is at (\d+),(\d+)""")
            val fromRegex = Regex("""(\w+) is ([+-]\d+),([+-]\d+) from (\w+)""")
            val betweenRegex = Regex("""(\w+) is between (\w+) and (\w+)""")

            val atMatches = atRegex.matchEntire(line)
            val fromMatches = fromRegex.matchEntire(line)
            val betweenMatches = betweenRegex.matchEntire(line)

            if (atMatches != null) {
                val id = atMatches.groups[1]!!.value
                val x = atMatches.groups[2]!!.value.toLong()
                val y = atMatches.groups[3]!!.value.toLong()
                locMap[id] = LocationEntry(x to y, mutableListOf())
            } else if (fromMatches != null) {
                val id = fromMatches.groups[1]!!.value
                val dx = fromMatches.groups[2]!!.value.toLong()
                val dy = fromMatches.groups[3]!!.value.toLong()
                val depend = fromMatches.groups[4]!!.value
                if (id !in locMap) {
                    locMap[id] = LocationEntry(null, mutableListOf(OffsetDependency(dx, dy, depend)))
                } else {
                    locMap[id]!!.depends.add(OffsetDependency(dx, dy, depend))
                }
            } else if (betweenMatches != null) {
                val id = betweenMatches.groups[1]!!.value
                val depend1 = betweenMatches.groups[2]!!.value
                val depend2 = betweenMatches.groups[3]!!.value
                if (id !in locMap) {
                    locMap[id] = LocationEntry(null, mutableListOf(BetweenDependency(depend1, depend2)))
                } else {
                    locMap[id]!!.depends.add(BetweenDependency(depend1, depend2))
                }
            }
        }

        return getLoc(locMap, "X")!!
    }

    val testInput = readInput("day7_test")

    check(part1(testInput) == 10185L to 13797L)
//    check(part2(testInput) == 0L)

    val input = readInput("day7")
    println(part1(input))
    println(part2(input))
}
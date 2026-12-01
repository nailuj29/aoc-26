fun main() {
    fun part1(input: List<String>): Long {
        val list = input.map { it.toLong() }
        val counts = mutableMapOf<Long, Long>()
        for  (item in list) {
            counts[item] = (counts[item] ?: 0) + 1
        }

        val sorted = counts.toList().sortedBy { it.second }.reversed()
        return sorted[0].first * sorted[1].first * sorted[2].first
    }

    fun part2(input: List<String>): Long {
        val list = input.map { it.toLong() }
        val counts = mutableMapOf<Long, Long>()
        for  (item in list) {
            counts[item] = (counts[item] ?: 0) + 1
        }

        val sorted = counts.toList().sortedBy { it.second }
        return sorted[0].first * sorted[1].first * sorted[2].first
    }

    val testInput = readInput("day1_test")

    check(part1(testInput) == 186276L)
    check(part2(testInput) == 193050L)

    val input = readInput("day1")
    println(part1(input))
    println(part2(input))
}
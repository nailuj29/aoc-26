fun main() {
    fun part1(input: List<String>): Long {
        var acc = 2026L

        for (line in input) {
            val command = line.split(" = ")[1].split(" if ").first()
            val ifClause = if (line.contains(" if ")) {
                val raw = line.split(" if ")[1]
                val num = raw.split(" ").last().toLong()
                val op = raw.split(" ")[1]
                { acc -> if (op == ">") acc > num else acc < num }
            } else {
                { _: Long -> true }
            }

            if (ifClause(acc)) {
                if (command.split(" ").contains("+")) {
                    val num = command.split(" ")[2].toLong()
                    acc += num
                } else {
                    val num = command.split(" ")[0].toLong()
                    acc = num - acc
                }
            }
        }

        return acc
    }

    fun part2(input: List<String>): Long {
        return -1L
    }

    val testInput = readInput("day11_test")

    check(part1(testInput) == 3545L)
    check(part2(testInput) == 40L)

    val input = readInput("day11")
    println(part1(input))
    println(part2(input))
}
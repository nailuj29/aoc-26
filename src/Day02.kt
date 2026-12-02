fun main() {
    val colors = "roygbv"

    fun part1(input: List<String>): Long {
        var pos = 0L
        for (char in input[0]) {
            pos++
            while (colors[(pos % 6).toInt()] != char) {
                pos++
            }
        }
        return pos
    }

    fun part2(input: List<String>): Long {
        val counts = colors.map { it to 0 }.toMap().toMutableMap()
        for (char in input[0]) {
            counts[char] = counts[char]!! + 1
        }

        var pos = 0L
        while (counts.any { it.value > 0 }) {
            var nextColor = pos % 6 // The best color is the one we're on
            var jumps = 6
            while (counts[colors[nextColor.toInt()]]!! == 0) {
                nextColor += 5
                nextColor %= 6
                jumps--
                if (nextColor == pos % 6) assert(false); // Prevent infinite loop
            }
            counts[colors[nextColor.toInt()]] = counts[colors[nextColor.toInt()]]!! - 1
            pos += jumps
        }

        return pos
    }

    val testInput = readInput("day2_test")
    val testInput2 = readInput("day2_test2")

    check(part1(testInput) == 30L)
    check(part2(testInput2) == 103L)

    val input = readInput("day2")
    println(part1(input))
    println(part2(input))
}
var cap = false

abstract class Button() {
    abstract fun pressInternal(i: Long): Long

    fun press(i: Long): Long {
        val new = pressInternal(i)
        return if (cap && new > 9999) i else new
    }
}

class AppendButton(val a: Long) : Button() {
    override fun pressInternal(i: Long): Long {
        return i * 10 + a
    }
}

class MulButton(val a: Long) : Button() {
    override fun pressInternal(i: Long): Long {
        return i * a
    }
}

open class DivButton(val a: Long) : Button() {
    override fun pressInternal(i: Long): Long {
        return i / a
    }
}

class ReplaceButton(val a: Long, val b: Long) : Button() {
    override fun pressInternal(i: Long): Long {
        val s = i.toString()
        return s.replace(a.toString(), b.toString()).toLong()
    }
}

class OctalButton() : Button() {
    override fun pressInternal(i: Long): Long {
        val s = i.toString(8)
        return s.toLong()
    }
}

class BkspButton() : DivButton(10) {}

fun main() {
    val found = mutableSetOf<Long>()
    fun findAllNumbers(buttons: List<Button>, num: Long, pressesLeft: Int) {
        found.add(num)
        if (pressesLeft == 0) return

        for (button in buttons) {
            findAllNumbers(buttons, button.press(num), pressesLeft - 1)
        }
    }

    fun findAllNumbers(buttons: List<Button>, num: Long) {
        if (!found.add(num)) return

        for (button in buttons) {
            findAllNumbers(buttons, button.press(num))
        }
    }

    fun part1(input: List<String>): Long {
        cap = false
        found.clear()
        val buttons = mutableListOf<Button>()
        for (button in input[0].split(" ")) {
            if (button.contains("*")) {
                buttons.add(MulButton(button.substring(2, button.length - 1).toLong()))
            } else if (button.contains("/")) {
                buttons.add(DivButton(button.substring(2, button.length - 1).toLong()))
            } else if (button.contains("->")) {
                val sides = button.split("->")
                val left = sides[0].substring(1).toLong()
                val right = sides[1].substring(0, sides[1].length - 1).toLong()
                buttons.add(ReplaceButton(left, right))
            } else if (button.contains("bksp")) {
                buttons.add(BkspButton())
            } else if (button.contains("oct")) {
                buttons.add(OctalButton())
            } else {
                buttons.add(AppendButton(button.substring(1, button.length - 1).toLong()))
            }
        }
        findAllNumbers(buttons, 0, 3)
        return found.sum()
    }


    fun part2(input: List<String>): Long {
        cap = true
        found.clear()
        val buttons = mutableListOf<Button>()
        for (button in input[0].split(" ")) {
            if (button.contains("*")) {
                buttons.add(MulButton(button.substring(2, button.length - 1).toLong()))
            } else if (button.contains("/")) {
                buttons.add(DivButton(button.substring(2, button.length - 1).toLong()))
            } else if (button.contains("->")) {
                val sides = button.split("->")
                val left = sides[0].substring(1).toLong()
                val right = sides[1].substring(0, sides[1].length - 1).toLong()
                buttons.add(ReplaceButton(left, right))
            } else if (button.contains("bksp")) {
                buttons.add(BkspButton())
            } else if (button.contains("oct")) {
                buttons.add(OctalButton())
            } else {
                buttons.add(AppendButton(button.substring(1, button.length - 1).toLong()))
            }
        }
        findAllNumbers(buttons, 0)
        return found.sum()
    }

    val testInput = readInput("day5_test")

    check(part1(testInput) == 4268L)
    check(part2(testInput) == 35332647L)

    val input = readInput("day5")
    println(part1(input))
    println(part2(input))
}
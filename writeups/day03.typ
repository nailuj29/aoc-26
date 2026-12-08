== Day 3: Foggy Forest
It only took 3 days this year for me to write code so inefficient I am almost embarrassed it's on my GitHub. I think that's a record for me.

=== Part 1
My solution here was fairly simple, just a brute force search of all possible squares formed at each location. It's O($n^3$), but it looks super efficient next to my part 2 solution.

Total time: *00:07:17*

=== Part 2
I ended up reusing a lot of my part 1 code here. The main change I added was a loop to check each possible "skew" value, which is added or subtracted from a coordinate of each corner to produce a clockwise rotation. This resulted in 4 nested loops, with a time complexity of O($n^4$). Yes, that is _quartic_ time. Yes, I absolutely should try to optimize this solution. Just incrementing a counter whenever I found a square resulted in me double counting some squares, so I added a `Set` of the corners of the square to another set, and used the size of that set to count the squares.
```kt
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
```
Yes, the code does run as slow as it looks. The `try`-`catch` block is a technique I use to avoid tediously checking if I am in bounds. If the array access gives an error at any time, it throws an exception which I can just ignore (the `if` statement would not have executed anyway in this case).

Delta time: *00:14:21*
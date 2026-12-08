== Day 2: Fulminating Farmland

=== Part 1
My solution was pretty simple here. I stored the position as a `Long`, then used modulo to identify which color I was on. I probably could have had a more elegant algorithm that wasn't just `++` to figure out the next position, but I am also not the best coder past midnight. 
```kt
for (char in input[0]) {
    pos++
    while (colors[(pos % 6).toInt()] != char) {
        pos++
    }
}
```
Every move has to increment `pos` by at least 1, then I simply continue advancing until I reach the desired color. `colors` is defined for both my solutions, and is just the string `"roygbv"`

Total time: *00:03:58*

=== Part 2
I had a lot of fun solving this one. Upon first reading the description, I thought this would be super difficult. However, the greedy algorithm of "pick the single move which will move the furthest _now_" works perfectly here. 
```kt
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
```

I keep a map of how many occurences of each color is remaining in the program, and loop through the colors in reverse order to identify which color will move the robot the furthest, starting with the color the robot is currently on. Again, this is definitely not optimal, sorting the program in `rvbgyo` order then running an identical algorithm to my part 1 solution would yield the same result.

Delta time: *00:13:55*